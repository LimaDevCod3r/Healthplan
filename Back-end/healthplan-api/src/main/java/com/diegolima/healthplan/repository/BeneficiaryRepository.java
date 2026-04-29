package com.diegolima.healthplan.repository;

import com.diegolima.healthplan.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

    Optional<Beneficiary> findByCpf(String cpf);
    boolean existsByCpfAndIdNot(String cpf, Long id);

}
