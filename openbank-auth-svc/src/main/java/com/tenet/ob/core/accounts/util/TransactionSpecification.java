package com.tenet.ob.core.accounts.util;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.tenet.ob.core.accounts.dto.transactions.TransactionFilterRequest;
import com.tenet.ob.core.accounts.entities.Transactions;

import jakarta.persistence.criteria.Predicate;

public class TransactionSpecification {

    private static final String ACCOUNT = "account";
    private static final String USER_ID = "userId";
    private static final String CATEGORY = "category";
    private static final String ID = "id";
    private static final String TRANSACTION_TYPE = "transactionType";
    private static final String TRANSACTION_STATUS = "transactionStatus";
    private static final String TRANSACTION_DATE = "transactionDate";
    private static final String AMOUNT = "amount";
    private static final String MERCHANT_NAME = "merchantName";

    private TransactionSpecification() {
    }

    public static Specification<Transactions> withFilters(
            String userId,
            TransactionFilterRequest filterRequest) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            /*
             * Mandatory predicate:
             * The user can only retrieve transactions belonging
             * to their own accounts.
             */
            predicates.add(
                    criteriaBuilder.equal(
                            root.get(ACCOUNT).get(USER_ID),
                            userId
                    )
            );

            if (filterRequest.categoryIds() != null
                    && !filterRequest.categoryIds().isEmpty()) {

                predicates.add(
                        root.get(CATEGORY)
                                .get(ID)
                                .in(filterRequest.categoryIds())
                );
            }

            if (filterRequest.transactionTypes() != null
                    && !filterRequest.transactionTypes().isEmpty()) {

                predicates.add(
                        root.get(TRANSACTION_TYPE)
                                .in(filterRequest.transactionTypes())
                );
            }

            if (filterRequest.transactionStatuses() != null
                    && !filterRequest.transactionStatuses().isEmpty()) {

                predicates.add(
                        root.get(TRANSACTION_STATUS)
                                .in(filterRequest.transactionStatuses())
                );
            }

            if (filterRequest.fromDate() != null) {

                LocalDateTime fromDate =
                        filterRequest.fromDate().atStartOfDay();

                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get(TRANSACTION_DATE),
                                fromDate
                        )
                );
            }

            if (filterRequest.toDate() != null) {

                /*
                 * Exclusive upper boundary ensures that every transaction
                 * on the requested toDate is included.
                 *
                 * For toDate=2026-11-18, the query becomes:
                 * transactionDate < 2026-11-19T00:00:00
                 */
                LocalDateTime exclusiveToDate =
                        filterRequest.toDate()
                                .plusDays(1)
                                .atStartOfDay();

                predicates.add(
                        criteriaBuilder.lessThan(
                                root.get(TRANSACTION_DATE),
                                exclusiveToDate
                        )
                );
            }

            if (filterRequest.minAmount() != null) {

                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get(AMOUNT),
                                filterRequest.minAmount()
                        )
                );
            }

            if (filterRequest.maxAmount() != null) {

                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get(AMOUNT),
                                filterRequest.maxAmount()
                        )
                );
            }

            if (filterRequest.merchantName() != null
                    && !filterRequest.merchantName().isBlank()) {

                String merchantNamePattern =
                        "%"
                        + filterRequest.merchantName()
                                .trim()
                                .toLowerCase()
                        + "%";

                predicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(
                                        root.get(MERCHANT_NAME)
                                ),
                                merchantNamePattern
                        )
                );
            }

            /*
             * Do not apply ordering for count queries.
             * This also keeps the specification compatible with
             * pagination if Pageable is introduced later.
             */
            if (!Long.class.equals(query.getResultType())
                    && !long.class.equals(query.getResultType())) {

                query.orderBy(
                        criteriaBuilder.desc(
                                root.get(TRANSACTION_DATE)
                        )
                );
            }

            return criteriaBuilder.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}
