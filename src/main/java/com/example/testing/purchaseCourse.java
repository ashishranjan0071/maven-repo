package com.example.testing;

public class purchaseCourse {
    private Course course;
    public boolean proceedWithCourse(Course course){
        this.course = course;
        return course.coursePurchased();
    }
}
