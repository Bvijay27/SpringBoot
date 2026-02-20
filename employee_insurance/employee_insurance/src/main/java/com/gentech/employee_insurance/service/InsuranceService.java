package com.gentech.employee_insurance.service;
import com.gentech.employee_insurance.dto.InsuranceDto;
import com.gentech.employee_insurance.entity.Insurance;
import org.springframework.stereotype.Service;

import java.util.List;


public interface InsuranceService {

    public InsuranceDto createinsurance(Insurance insurance);
    public InsuranceDto updateinsurance(Insurance insurance,Integer id);
    public List<InsuranceDto> getallinsurances();
    public InsuranceDto getinsurancebyid(Integer id);
    public void deleteinsurancebyid(Integer id);
}

