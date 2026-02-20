package com.gentech.College.serviceimpl;

import com.gentech.College.dto.CollegeDto;
import com.gentech.College.entity.College;
import com.gentech.College.mapping.CollegeMapping;
import com.gentech.College.repository.CollegeRepository;
import com.gentech.College.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CollegeServiceImpl  implements CollegeService {
    @Autowired
    private CollegeRepository repository;
    @Override
    public String createCollege(College college) {
         repository.save(college);
        return "College Created Succesfully";
    }

    @Override
    public List<CollegeDto> getAllCollege() {
        return repository.getAllCollege().stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }

    @Override
    public List<CollegeDto> findByUniversity(String unv) {
        return repository.findByUniversity(unv).stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }

    @Override
    public List<CollegeDto> findByLocation(String colloc) {
        return repository.findByLocation(colloc).stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }

    @Override
    public List<CollegeDto> findByEstablishedYear(Integer estyr) {
        return repository.findByEstablishedYear(estyr).stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }

    @Override
    public List<CollegeDto> findCreatedAfter(Date date) {
        return repository.findCreatedAfter(date).stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }

    @Override
    public List<CollegeDto> findByLocationAndUniversity(String colloc, String unv) {
        return repository.findByLocationAndUniversity(colloc,unv).stream().map((College)-> CollegeMapping.maptoCollegeDto(College)).collect(Collectors.toList());
    }
}
