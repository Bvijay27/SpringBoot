package com.gentech.employee_insurance.serviceimpl;

import com.gentech.employee_insurance.dto.InsuranceDto;
import com.gentech.employee_insurance.entity.Insurance;
import com.gentech.employee_insurance.exception.ResourceNotFoundException;
import com.gentech.employee_insurance.mapping.InsuranceDtoMapping;
import com.gentech.employee_insurance.repository.InsuranceRepository;
import com.gentech.employee_insurance.service.InsuranceService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InsuranceServiceImpl implements InsuranceService {
    InsuranceRepository repository;
    public InsuranceServiceImpl(InsuranceRepository repo){
        this.repository=repo;
    }

    @Override
    public InsuranceDto createinsurance(Insurance insurance) {
        repository.save(insurance);
        return InsuranceDtoMapping.maptoInsuranceDto(insurance);
    }

    @Override
    public InsuranceDto updateinsurance(Insurance insure, Integer id) {
        Insurance insurance=repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("requested id"+id+"not found!"));
        insurance.setInsuranceid(id);
        insurance.setInsurancename(insure.getInsurancename());
        insurance.setInsurancetype(insure.getInsurancetype());
        insurance.setDescription(insure.getDescription());

        Insurance insurnaces=repository.save(insurance);
        return InsuranceDtoMapping.maptoInsuranceDto(insurnaces);
    }

    @Override
    public List<InsuranceDto> getallinsurances() {
        List<InsuranceDto> collect = repository.findAll().stream().map(insurance -> InsuranceDtoMapping.maptoInsuranceDto(insurance)).collect(Collectors.toList());
        return collect;

    }

    @Override
    public InsuranceDto getinsurancebyid(Integer id) {
        Insurance insurance=repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("requested id"+id+"not found!"));
        return InsuranceDtoMapping.maptoInsuranceDto(insurance);
    }

    @Override
    public void deleteinsurancebyid(Integer id) {
        Insurance insurance=repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("requested id"+id+"not found!"));
        repository.delete(insurance);

    }
}

