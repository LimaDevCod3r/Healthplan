package com.diegolima.healthplan.service;

import com.diegolima.healthplan.dto.input.BeneficiaryInput;
import com.diegolima.healthplan.dto.input.BeneficiaryStatusInput;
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


    public BeneficiaryOutput create(BeneficiaryInput input) {
        var beneficiaryOptional = beneficiaryRepository.findByCpf(input.cpf());

        if (beneficiaryOptional.isPresent()) {
            var beneficiary = beneficiaryOptional.get();

            return switch (beneficiary.getStatus()) {
                case ACTIVE -> throw new RuntimeException("CPF is already registered in the system.");

                case SUSPENDED -> throw new RuntimeException("Beneficiary is suspended and cannot be created again.");

                case INACTIVE -> {
                    beneficiary.setName(input.name());
                    beneficiary.setCpf(input.cpf());
                    beneficiary.setDateOfBirth(input.dateOfBirth());
                    beneficiary.setStatus(BeneficiaryStatus.ACTIVE);

                    var reactivatedBeneficiary = beneficiaryRepository.save(beneficiary);

                    yield beneficiaryMapper.toResponse(reactivatedBeneficiary);
                }
            };
        }

        var entity = beneficiaryMapper.toEntity(input);
        var savedBeneficiary = beneficiaryRepository.save(entity);

        return beneficiaryMapper.toResponse(savedBeneficiary);
    }


    public PaginatedOutput<BeneficiaryOutput> findAll(Pageable pageable) {
        var beneficiariesPage = beneficiaryRepository.findAllByStatusNot(BeneficiaryStatus.INACTIVE, pageable);

        return paginationMapper.toResponse(
                beneficiariesPage, beneficiaryMapper::toResponse
        );
    }

    public BeneficiaryOutput findById(Long id) {
        var beneficiary = beneficiaryRepository.findByIdAndStatusNot(id, BeneficiaryStatus.INACTIVE)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        return beneficiaryMapper.toResponse(beneficiary);
    }

    public void updateById(Long id, BeneficiaryInput input) {
        var beneficiary = beneficiaryRepository.findByIdAndStatusNot(id, BeneficiaryStatus.INACTIVE)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        var cpfAlreadyUsedByAnotherBeneficiary =
                beneficiaryRepository.existsByCpfAndIdNot(input.cpf(), id);

        if (cpfAlreadyUsedByAnotherBeneficiary) {
            throw new RuntimeException("CPF is already registered for another beneficiary.");
        }

        beneficiary.setName(input.name());
        beneficiary.setCpf(input.cpf());
        beneficiary.setDateOfBirth(input.dateOfBirth());
        beneficiary.setStatus(BeneficiaryStatus.fromString(input.status()));

        var updatedBeneficiary = beneficiaryRepository.save(beneficiary);

        beneficiaryMapper.toResponse(updatedBeneficiary);
    }


    public void deleteById(Long id) {
        var beneficiary = beneficiaryRepository.findByIdAndStatusNot(id, BeneficiaryStatus.INACTIVE)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        beneficiary.setStatus(BeneficiaryStatus.INACTIVE);

        beneficiaryRepository.save(beneficiary);
    }

    public void updateStatus(Long id, BeneficiaryStatusInput input) {
        var beneficiary = beneficiaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));
        var status = BeneficiaryStatus.fromString(input.status());
        beneficiary.setStatus(status);
        beneficiaryRepository.save(beneficiary);
    }

}
