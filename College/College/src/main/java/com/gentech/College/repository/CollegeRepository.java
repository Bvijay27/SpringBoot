package com.gentech.College.repository;

import com.gentech.College.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface  CollegeRepository extends JpaRepository<College, Integer> {
    // insert from tbl_college
    @Query(value="INSERT INTO tbl_college(colname,colloc,unv,estyr,created_at,updated_at)"+
    "VALUES(:colname,:colloc,:unv,:estyr,:created_at,:updated_at,NOW(),NOW())",nativeQuery = true)
Integer insertCollege(@Param("colname,colloc,unv,estyr,created_at,updated_at") String colname,
                  @Param("colloc") String Colloc,
                  @Param("unv") String unv,
                  @Param("estyr") Integer estyr);


//Add by JPQL method

    //1. Get all College(JPQL)
    @Query("SELECT c from College c")
   List<College> getAllCollege();

    //2. FInd College by university (use tbl_college for all and entity data for university)
    @Query("SELECT c from College c WHERE c.university = :unv")
   List<College> findByUniversity(@Param("unv") String unv);

    //3. Find College by location(usr tbl_college for all and entity data for location)
    @Query("SELECT c FROM College c WHERE c.location = :colloc")
    List<College> findByLocation(@Param("colloc") String colloc);

    //4. Find College by established year(usr tbl_college for all and entity data for estyear)
    @Query("SELECT c FROM College c WHERE c.estyear = :estyr")
     List<College> findByEstablishedYear(@Param("estyr") Integer estyr);

   //5.Find College created after date
    @Query("SELECT c FROM College c WHERE c.createdAt >:date")
   List<College> findCreatedAfter(@Param("date") Date date);

    //6. Find college by location and university name
    @Query("SELECT c FROM College c WHERE c.location = :colloc AND c.university = :unv")
    List<College> findByLocationAndUniversity(@Param("colloc") String colloc,
                                              @Param("unv") String unv);


}
