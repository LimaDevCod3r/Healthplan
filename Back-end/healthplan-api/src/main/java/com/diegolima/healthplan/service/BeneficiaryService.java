package com.diegolima.healthplan.service;

import com.diegolima.healthplan.dto.input.BeneficiaryInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.dto.output.PaginatedOutput;
import com.diegolima.healthplan.entity.enums.BeneficiaryStatus;
import com.diegolima.healthplan.mapper.BeneficiaryMapper;
import com.diegolima.healthplan.mapper.PaginationMapper;
import com.diegolima.healthplan.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final BeneficiaryMapper beneficiaryMapper;
    private final PaginationMapper paginationMapper;


    public BeneficiaryOutput create(BeneficiaryInput beneficiaryInput) {

        var beneficiary = beneficiaryRepository.findByCpf(beneficiaryInput.cpf());

        if (beneficiary.isPresent()) {
            throw new RuntimeException("CPF is already registered in the system.");
        }

        var entity = beneficiaryMapper.toEntity(
                beneficiaryInput
        );

        return beneficiaryMapper.toResponse(beneficiaryRepository.save(entity));

    }


    public PaginatedOutput<BeneficiaryOutput> findAll(Pageable pageable) {
        var beneficiariesPage = beneficiaryRepository.findAll(pageable);

        return paginationMapper.toResponse(
                beneficiariesPage, beneficiaryMapper::toResponse
        );
    }

    public BeneficiaryOutput findById(Long id) {
        var beneficiary = beneficiaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("beneficiary not found")
                );

        return beneficiaryMapper.toResponse(beneficiary);
    }

    public void updateById(Long id, BeneficiaryInput input) {
        var beneficiary = beneficiaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        var cpfAlreadyUsedByAnotherBeneficiary =
                beneficiaryRepository.existsByCpfAndIdNot(input.cpf(), id);

        if (cpfAlreadyUsedByAnotherBeneficiary) {
            throw new RuntimeException("CPF is already registered for another beneficiary.");
        }

        beneficiary.setName(input.name());
        beneficiary.setCpf(input.cpf());
        beneficiary.setDateOfBirth(input.dateOfBirth());
        beneficiary.setStatus(BeneficiaryStatus.valueOf(input.status()));

        var updatedBeneficiary = beneficiaryRepository.save(beneficiary);

        beneficiaryMapper.toResponse(updatedBeneficiary);
    }

}
