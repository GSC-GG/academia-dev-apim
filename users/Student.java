package academiadev.users;

import academiadev.courses.Courses;
import academiadev.courses.Enrollments;
import java.util.ArrayList;
import java.util.List;

public class Student extends User{

    private List<Enrollments>  enrollments;

    public Student() {
        super(null, null);
    }

    public List<Enrollments> getEnrollments() {
        return enrollments;
    }
    public void setEnrollments(List<Enrollments> enrollments) {
        this.enrollments = enrollments;
    }
    public enum SubscriptionPlan {
        BasicPlan, PremiumPlan;
    }
    private SubscriptionPlan sPlan;
    public SubscriptionPlan getsPlan() {
        return sPlan;
    }
    public void setsPlan(SubscriptionPlan sPlan) {
        this.sPlan = sPlan;
    }
    public Student(String name, String email, SubscriptionPlan sPlan) {
        super(name, email);
        this.sPlan = sPlan;
        this.enrollments = new ArrayList<>();
    }

    public void enroll(Enrollments e) {
        this.enrollments.add(e);
    }

    public void unroll(Enrollments e) {
        enrollments.remove(e);
    }

public boolean isEnrolledIn(Courses course) {
    for (Enrollments e : enrollments) {
        if (e.getCourse().equals(course)) {
            return true;
        }
    }
    return false;
}

}
