package com.model;

public class Course {
    private int courseId;
    private String courseName;
    private String courseCode;
    private String duration;

    public Course() {
    }

    public Course(String courseName, String courseCode, String duration) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}