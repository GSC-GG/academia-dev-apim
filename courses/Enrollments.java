package academiadev.courses;

import academiadev.users.*;

public class Enrollments {
    Student student;
    Courses course;
    int progress;

    public int getProgress() {
        return progress;
    }
    public void setProgress(int progress) {
        this.progress = progress;
    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public Courses getCourse() {
        return course;
    }
    public void setCourse(Courses course) {
        this.course = course;
    }

    public Enrollments(Student student, Courses course) {
        this.student = student;
        this.course = course;
        this.progress = 0;
    }

}