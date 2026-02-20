package com.gentech.College.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Table(name="tbl_college")
public class College {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    @Column(name="collid")
    private Integer id;

    @Column(name="colname")
    private String name;

    @Column(name="colloc")
    private String location;

    @Column(name="unv")
    private String university;

    @Column(name="estyr")
    private Integer estyear;

    @CreationTimestamp
    @Column(name="created_at")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    private Date updatedAt;

    public College() {
    }

    public College(Integer id, String name, String location, String university, int estyear, Date createdAt, Date updatedAt) {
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
