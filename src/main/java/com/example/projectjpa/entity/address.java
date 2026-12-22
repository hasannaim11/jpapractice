package com.example.projectjpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "address")
public class address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String city;
    private String state;
    private String country;

    @OneToOne(mappedBy = "address")
    private student student;

    public address() {
    }

    public address(Long id,String city,String state,String country) {
        this.id = id;
        this.city=city;
        this.state=state;
        this.country=country;
    }

    public address(Long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
