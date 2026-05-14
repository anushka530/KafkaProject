package com.kafkaexample.ProducerService.model;

public class Course {
    private String CourseId;
    private String title;
    private String trainer;
    private double price;
    Course(){}
    public String getCourseId() {
        return CourseId;
    }

    public void setCourseId(String courseId) {
        CourseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Course{" +
                "CourseId='" + CourseId + '\'' +
                ", title='" + title + '\'' +
                ", trainer='" + trainer + '\'' +
                ", price=" + price +
                '}';
    }
}
