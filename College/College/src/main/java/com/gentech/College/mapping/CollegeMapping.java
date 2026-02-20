package com.gentech.College.mapping;

import com.gentech.College.dto.CollegeDto;
import com.gentech.College.entity.College;


public class CollegeMapping {

    public static CollegeDto maptoCollegeDto(College college){
        return new CollegeDto(college.getId(), college.getName(),college.getLocation(),college.getUniversity(),college.getEstyear(),college.getCreatedAt(),college.getUpdatedAt());
    }
    public static College maptodtoCollege(CollegeDto collegedto){
        return new College(collegedto.getId(), collegedto.getName(),collegedto.getLocation(),collegedto.getUniversity(),collegedto.getEstyear(),collegedto.getCreatedAt(),collegedto.getUpdatedAt());
    }
}
