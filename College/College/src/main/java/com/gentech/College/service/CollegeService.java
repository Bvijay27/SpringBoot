package com.gentech.College.service;

import com.gentech.College.dto.CollegeDto;
import com.gentech.College.entity.College;

import java.util.Date;
import java.util.List;

public interface CollegeService {
String createCollege(College college);
    List<CollegeDto>getAllCollege();
    List<CollegeDto>findByUniversity(String unv);
    List<CollegeDto>findByLocation(String colloc);
    List<CollegeDto>findByEstablishedYear(Integer estyr);
    List<CollegeDto>findCreatedAfter(Date date);
    List<CollegeDto>findByLocationAndUniversity(String colloc ,String unv);

}
