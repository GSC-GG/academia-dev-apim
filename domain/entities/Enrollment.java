package domain.entities;

import domain.exceptions.EnrollmentException;

public class Enrollment {
    private Course course;
    private Student student;
    private int progressPercentage;

    public Enrollment(Course course, Student student) {
        this.course = course;
        this.student = student;
        this.progressPercentage = 0;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(int progressPercentage) throws EnrollmentException {
        if (progressPercentage < 0 || progressPercentage > 100) {
            throw new EnrollmentException("Invalid progress value.");
        }
        this.progressPercentage = progressPercentage;
    }

    public void addProgressPercentage(int value) throws EnrollmentException {
        if (this.progressPercentage + value < 0 || this.progressPercentage + value > 100) {
            throw new EnrollmentException("Invalid progress value.");
        }
        this.progressPercentage += progressPercentage;
    }
}
