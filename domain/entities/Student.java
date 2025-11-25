package domain.entities;

import java.util.ArrayList;
import java.util.List;

import domain.enums.CourseStatus;
import domain.exceptions.EnrollmentException;

public class Student extends User {

    private SubscriptionPlan subscriptionPlan;
    private List<Enrollment> enrollments = new ArrayList<>();

    public Student(String name, String email, SubscriptionPlan subscriptionPlan) {
        super(name, email);
        this.setSubscriptionPlan(subscriptionPlan);
    }

    public SubscriptionPlan getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public int enrollmentsNumber() {
        return this.enrollments.size();
    }

    private void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public void deleteEnrollment(Enrollment enrollment) {
        this.enrollments.remove(enrollment);
    }

    public boolean isEnrolledInCourse(Course course) {
        return this.enrollments.contains(course);
    }

    public boolean canEnroll() {
        return (this.enrollmentsNumber() < this.subscriptionPlan.getMaxEnrollments());
    }
    
    public Enrollment enrollInCourse(Course course) throws EnrollmentException {
        if (!this.canEnroll()) {
            throw new EnrollmentException("Achieved maximum number of enrollments for the current subscription plan.");
        }
        if (course.getStatus() == CourseStatus.INACTIVE) {
            throw new EnrollmentException("Course status is inactive.");
        }
        if (this.isEnrolledInCourse(course)) {
            throw new EnrollmentException("Student is already enrolled in the course.");
        }
        Enrollment enrollment = new Enrollment(course, this);
        this.addEnrollment(enrollment);
        return enrollment;
    }
}
