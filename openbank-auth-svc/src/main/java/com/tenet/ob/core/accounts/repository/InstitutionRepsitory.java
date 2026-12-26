package com.tenet.ob.core.accounts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tenet.ob.core.accounts.entities.Institution;
import com.tenet.ob.core.accounts.enums.InstitutionStatus;

@Repository
public interface InstitutionRepsitory extends JpaRepository<Institution, Long> {

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id);

    List<Institution> findAllByOrderByNameAsc();

    List<Institution> findByStatusOrderByNameAsc(
            InstitutionStatus status);
}
