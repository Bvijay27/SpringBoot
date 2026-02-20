package com.gentech.Employee.repository;


import com.gentech.Employee.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface EmployeeRepository  extends JpaRepository<Employee, Integer> {

     //Apply JPQL Method
    // To Post VAlUE
    @Transactional
    @Modifying
    @Query(value="INSERT INTO tbl_employee(empfname,emplname,empage,empdesc,empsal,emplocation,phoneno,created_at,updated_at)"+
    "VALUES(:empfname,:emplname,:empage,:empdesc,:empsal,:emplocation,:phoneno,NOW(),NOW())",nativeQuery=true)
     Integer insertEmployee(@Param("empfname") String empfname,
                   @Param("emplname") String emplname,
                   @Param("empage") String empage,
                   @Param("empdesc") String empdesc,
                   @Param("empsal") String empsal,
                   @Param("emplocation") String emplocation,
                   @Param("phoneno") String phoneno);

    //Add by JPQL

    // 1. Get all employees (JPQL)
     @Query("SELECT e FROM Employee e")
     List<Employee> getAllEmployees();

    // 2. Find employee by firstname(JPQL)
    @Query("SELECT e FROM Employee e WHERE e.employeefirstname = :empfname")
    List<Employee> findByEmpFirstName(@Param("empfname") String empfname);

    // 3. Find employee by lastname
    @Query("SELECT e FROM Employee e WHERE e.employeelastname = :emplname")
    List<Employee> findByLastName(@Param("emplname") String empnlame);

    // 4. Find employee by age
    @Query("SELECT e FROM Employee e WHERE e.employeeage= :empage")
    List<Employee>findByAge(@Param("empage") String empage);

    // 5. Find employees by description (LIKE)
    @Query("SELECT e FROM Employee e WHERE e.employeedescription LIKE %:empdesc%")
    List<Employee> findByDescriptionLike(@Param("empdesc") String empdesc);

    // 6. Find employees created after a date
    @Query("SELECT e FROM Employee e WHERE e.createdAt > :date")
    List<Employee> findCreatedAfter(@Param("date") Date date);

    // 7. Find employees by firstname OR lastname
    @Query("SELECT e FROM Employee e WHERE e.employeefirstname = :empfname OR e.employeelastname = :emplname")
    List<Employee> findByFNameOrLName(@Param("empfname") String empfname,
                                      @Param("emplname") String emplname);

    //8. Find employees by firstname AND lastname
    @Query("SELECT e FROM Employee e WHERE e.employeefirstname = :empfname AND e.employeelastname = :emplname")
    List<Employee> findByFNameAndLName(@Param("empfname") String empfname,
                                      @Param("emplname") String emplname);

    // 9. Count employees by description
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.employeedescription = :empdesc")
    Long countByDescription(@Param("empdesc") String empdesc);

    // 10. Get only employee firstnames
    @Query("SELECT e.employeefirstname FROM Employee e")
    List<String> getAllEmployeeNames();

    // 11. Delete employee by location
    @Query("DELETE FROM Employee e WHERE e.employeelocation = :emplocation")
    void deleteByLocation(@Param("emplocation") String emplocation);

    // 12. Update employee address by ID
    @Transactional
    @Modifying
    @Query("UPDATE Employee e SET e.employeelocation = :emplocation WHERE e.employeeid = :empid")
    int updateEmployeeLocation(@Param("emplocation") String emplocation,
                              @Param("employeeid") Integer empid);

    // 13. Update employee firstname and age  by ID
    @Transactional
    @Modifying
    @Query("UPDATE Employee e SET e.employeefirstname = :empfname, e.employeeage = :empage WHERE e.employeeid = :empid")
    int updateFirstnameANDAge(@Param("empfname") String empfname,
                            @Param("empage") String empage,
                            @Param("empid") Integer empid);

    // 14. Update phonenumber by ID
    @Transactional
    @Modifying
    @Query("UPDATE Employee e SET e.phonenumber = :phoneno WHERE e.employeeid = :empid")
    int updateEmail(@Param("phoneno") String phonenon,
                    @Param("empid") Integer empid);






}
