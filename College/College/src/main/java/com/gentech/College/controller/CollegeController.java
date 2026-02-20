package com.gentech.College.controller;
import com.gentech.College.dto.CollegeDto;
import com.gentech.College.entity.College;
import com.gentech.College.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CollegeController {
    @Autowired
    private CollegeService service;

@PostMapping("/createCollege")
public ResponseEntity<String> createCollege(@RequestBody College college){
    String res=service.createCollege(college);
 return new ResponseEntity<>(res, HttpStatus.CREATED);
}

@GetMapping("/getallcolleges")
   public ResponseEntity<List<CollegeDto>>  getAllCollege(){

    return new ResponseEntity<>(service.getAllCollege(),HttpStatus.OK);
}

@GetMapping("/getbyuniversity")
public ResponseEntity<List<CollegeDto>> findByUniversity(@RequestParam String unv){
    return new ResponseEntity<>(service.findByUniversity(unv),HttpStatus.OK);
}

@GetMapping("/getbycollegelocation")
public ResponseEntity<List<CollegeDto>> findByLocation(@RequestParam String colloc){
    return new ResponseEntity<>(service.findByLocation(colloc),HttpStatus.OK);
}

@GetMapping("/getbyestablishedyear")
public ResponseEntity<List<CollegeDto>> findByEstablishedYear(@RequestParam Integer estyr){
    return new ResponseEntity<>(service.findByEstablishedYear(estyr),HttpStatus.OK);
}
@GetMapping("/getbydate")
    public ResponseEntity<List<CollegeDto>> findCreatedAfter(@RequestParam Date date){
        return new ResponseEntity<>(service.findCreatedAfter(date),HttpStatus.OK);
    }
    @GetMapping("/getbylocationuniversity")
    public ResponseEntity<List<CollegeDto>> findByLocationAndUniversity(@RequestParam String colloc, @RequestParam String unv){
    return new ResponseEntity<>(service.findByLocationAndUniversity(colloc,unv),HttpStatus.OK);
 }
}
