package com.diegolima.healthplan.repository;

import com.diegolima.healthplan.entity.Beneficiary;
import com.diegolima.healthplan.entity.enums.BeneficiaryStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

    Optional<Beneficiary> findByCpf(String cpf);
    boolean existsByCpfAndIdNot(String cpf, Long id);
    Page<Beneficiary> findAllByStatusNot(BeneficiaryStatus status, Pageable pageable);
    Optional<Beneficiary> findByIdAndStatusNot(Long id, BeneficiaryStatus status);

}
