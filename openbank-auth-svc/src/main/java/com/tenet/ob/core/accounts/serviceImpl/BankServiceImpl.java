package com.tenet.ob.core.accounts.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tenet.ob.core.accounts.dto.account.BankConnectRequest;
import com.tenet.ob.core.accounts.dto.account.BankConnectionResponse;
import com.tenet.ob.core.accounts.dto.account.BankRequestDTO;
import com.tenet.ob.core.accounts.dto.account.BankResponse;
import com.tenet.ob.core.accounts.dto.account.InstitutionResponse;
import com.tenet.ob.core.accounts.entities.Institution;
import com.tenet.ob.core.accounts.enums.InstitutionStatus;
import com.tenet.ob.core.accounts.exceptions.DuplicateInstitutionException;
import com.tenet.ob.core.accounts.exceptions.InstitutionNotFoundException;
import com.tenet.ob.core.accounts.exceptions.InvalidInstitutionIdException;
import com.tenet.ob.core.accounts.exceptions.InvalidInstitutionRequestException;
import com.tenet.ob.core.accounts.repositories.InstitutionRepository;
import com.tenet.ob.core.accounts.repository.InstitutionRepsitory;
import com.tenet.ob.core.accounts.service.BankService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {

    private static final Logger logger =
            LoggerFactory.getLogger(BankServiceImpl.class);

    private final InstitutionRepsitory institutionRepository;

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<List<InstitutionResponse>> fetchAllInstitutions() {

        logger.debug("Fetching all active institutions");

        List<InstitutionResponse> response =
                institutionRepository
                        .findByStatusOrderByNameAsc(InstitutionStatus.ACTIVE)
                        .stream()
                        .map(this::toInstitutionResponse)
                        .toList();

        logger.debug("Fetched {} active institutions", response.size());

        return ResponseEntity.ok(response);
    }

    @Override
    @Transactional
    public ResponseEntity<BankResponse> createBankDetails(
            BankRequestDTO request) {

        String normalisedCode = normaliseCode(request.code());

        if (institutionRepository.existsByCodeIgnoreCase(normalisedCode)) {
            throw new DuplicateInstitutionException(normalisedCode);
        }

        Institution institution = Institution.builder()
                .name(request.name().trim())
                .code(normalisedCode)
                .type(request.type())
                .logoUrl(trimToNull(request.logoUrl()))
                .country(normaliseCountry(request.country()))
                .ifscPrefix(normaliseIfscPrefix(request.ifscPrefix()))
                .status(request.status() != null
                        ? request.status()
                        : InstitutionStatus.ACTIVE)
                .build();

        Institution savedInstitution =
                institutionRepository.save(institution);

        logger.info(
                "Institution created successfully with id={} and code={}",
                savedInstitution.getId(),
                savedInstitution.getCode());

        BankResponse response = toBankResponse(
                savedInstitution,
                "Institution created successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Override
    @Transactional
    public ResponseEntity<BankResponse> updateBankDetails(
            Long institutionId,
            BankRequestDTO request) {

        validatePatchRequest(request);

        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(
                        () -> new InstitutionNotFoundException(institutionId));

        applyPatch(institution, request);

        Institution updatedInstitution =
                institutionRepository.save(institution);

        logger.info(
                "Institution updated successfully with id={}",
                updatedInstitution.getId());

        BankResponse response = toBankResponse(
                updatedInstitution,
                "Institution updated successfully");

        return ResponseEntity.ok(response);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<InstitutionResponse> getInstitutionDetails(
            Long institutionId) {

        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(
                        () -> new InstitutionNotFoundException(institutionId));

        return ResponseEntity.ok(
                toInstitutionResponse(institution));
    }

    @Override
    public ResponseEntity<BankConnectionResponse> connectBankAccount(
            BankConnectRequest request) {

        /*
         * This operation cannot be implemented correctly from the Institution
         * entity alone.
         *
         * Connecting an account normally requires:
         * 1. Customer/user identification
         * 2. Aggregator/provider interaction
         * 3. Consent or authorisation token
         * 4. Connected account persistence
         * 5. BankConnectionResponse field definitions
         *
         * Implement this after BankConnectRequest, BankConnectionResponse,
         * ConnectedBankAccount and aggregator client contracts are available.
         */

        throw new UnsupportedOperationException(
                "Bank account connection flow is not implemented");
    }

    private void applyPatch(
            Institution institution,
            BankRequestDTO request) {

        if (request.name() != null) {
            institution.setName(requireNonBlank(
                    request.name(),
                    "Institution name cannot be blank"));
        }

        if (request.code() != null) {
            String normalisedCode = requireNonBlank(
                    request.code(),
                    "Institution code cannot be blank")
                    .toUpperCase();

            boolean duplicate =
                    institutionRepository.existsByCodeIgnoreCaseAndIdNot(
                            normalisedCode,
                            institution.getId());

            if (duplicate) {
                throw new DuplicateInstitutionException(normalisedCode);
            }

            institution.setCode(normalisedCode);
        }

        if (request.type() != null) {
            institution.setType(request.type());
        }

        if (request.logoUrl() != null) {
            institution.setLogoUrl(trimToNull(request.logoUrl()));
        }

        if (request.country() != null) {
            String country = requireNonBlank(
                    request.country(),
                    "Country cannot be blank");

            institution.setCountry(country.toUpperCase());
        }

        if (request.ifscPrefix() != null) {
            institution.setIfscPrefix(
                    normaliseIfscPrefix(request.ifscPrefix()));
        }

        if (request.status() != null) {
            institution.setStatus(request.status());
        }
    }

    private void validatePatchRequest(BankRequestDTO request) {

        if (request == null) {
            throw new InvalidInstitutionRequestException(
                    "Bank request cannot be null");
        }

        boolean noFieldsProvided =
                request.name() == null
                && request.code() == null
                && request.type() == null
                && request.logoUrl() == null
                && request.country() == null
                && request.ifscPrefix() == null
                && request.status() == null;

        if (noFieldsProvided) {
            throw new InvalidInstitutionRequestException(
                    "At least one field must be provided for update");
        }
    }

    private InstitutionResponse toInstitutionResponse(
            Institution institution) {

        return new InstitutionResponse(
                institution.getId(),
                institution.getName(),
                institution.getCode(),
                institution.getType(),
                institution.getLogoUrl(),
                institution.getCountry(),
                institution.getIfscPrefix(),
                institution.getStatus(),
                institution.getCreatedAt(),
                institution.getUpdatedAt());
    }

    private BankResponse toBankResponse(
            Institution institution,
            String message) {

        return new BankResponse(
                institution.getId(),
                institution.getName(),
                institution.getCode(),
                institution.getStatus(),
                message,
                institution.getCreatedAt(),
                institution.getUpdatedAt());
    }

    private String requireNonBlank(
            String value,
            String message) {

        if (value == null || value.isBlank()) {
            throw new InvalidInstitutionRequestException(message);
        }

        return value.trim();
    }

    private String normaliseCode(String code) {
        return requireNonBlank(
                code,
                "Institution code is required")
                .toUpperCase();
    }

    private String normaliseCountry(String country) {
        return requireNonBlank(
                country,
                "Country is required")
                .toUpperCase();
    }

    private String normaliseIfscPrefix(String ifscPrefix) {

        if (ifscPrefix == null || ifscPrefix.isBlank()) {
            return null;
        }

        return ifscPrefix.trim().toUpperCase();
    }

    private String trimToNull(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}