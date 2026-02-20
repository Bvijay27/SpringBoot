package com.gentech.employee_insurance.mapping;


import com.gentech.employee_insurance.dto.InsuranceDto;
import com.gentech.employee_insurance.entity.Insurance;

public class InsuranceDtoMapping {

    public static InsuranceDto maptoInsuranceDto(Insurance insurance){
        return new InsuranceDto(insurance.getInsuranceid(),insurance.getInsurancename(),insurance.getInsurancetype(),insurance.getDescription());
    }
    public static Insurance maptoInsurance(InsuranceDto insurance){
        return new Insurance(insurance.getInsuranceid(),insurance.getInsurancename(),insurance.getInsurancetype(),insurance.getDescription());
    }
}

