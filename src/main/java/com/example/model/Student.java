package com.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class Student {
    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("university")
    private String university;

    @JsonProperty("faculty")
    private String faculty;

    @JsonProperty("phone")
    private String phone;

    @JsonProperty("group")
    private String group;

    public Student() {}

    public Student(String firstName, String lastName, String university, String faculty, String phone, String group) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.university = university;
        this.faculty = faculty;
        this.phone = phone;
        this.group = group;
    }

    // getters and setters omitted for brevity

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + university + ", " + faculty + ", " + group + ")";
    }
}