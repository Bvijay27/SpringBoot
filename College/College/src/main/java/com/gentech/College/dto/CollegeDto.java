package com.gentech.College.dto;

import jakarta.persistence.Column;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

public class CollegeDto {
    private Integer id;
    private String name;
    private String location;
    private String university;
    private Integer estyear;
    private Date createdAt;
    private Date updatedAt;

    public CollegeDto(Integer id, String name, String location, String university, Integer estyear, Date createdAt, Date updatedAt) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.university = university;
        this.estyear = estyear;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public Integer getEstyear() {
        return estyear;
    }

    public void setEstyear(Integer estyear) {
        this.estyear = estyear;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}
