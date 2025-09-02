package academiadev.menu;

import academiadev.courses.*;
import academiadev.courses.Courses.Status;
import academiadev.helpers.Default;
import academiadev.helpers.SupportTicket;
import academiadev.users.*;
import academiadev.users.Student.SubscriptionPlan;
import java.util.HashMap;
import java.util.Scanner;

public class UserMenu {
    public void menu(Default d, String email) {
        Student student = getStudent(d, email);
        HashMap<Integer, Student> n = d.getStudents();

        Scanner scanner = new Scanner(System.in);
        int choice = 99;
        do {
            System.out.println("1. Enroll into a course");
            System.out.println("2. Check your enrollments");
            System.out.println("3. List available courses");
            System.out.println("4. Cancel enrollment");
            System.out.println("5. Update course progress");
            System.out.println("6. Create a new ticket");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input, please enter a number.");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    enrollMenu(student, (HashMap<Integer, Courses>) d.getCourses(), scanner);
                    break;
                case 2:
                    showEnrollments(student);
                    break;
                case 3:
                    listCourses((HashMap<Integer, Courses>) d.getCourses());
                    break;
                case 4:
                    cancelEnrollment(student, scanner);
                    break;
                case 5:
                    updateProgress(student, scanner);   
                    break;
                case 6:
                    openTicket(d, scanner);
                default:
                    break;
            }
        } while (choice != 0);
        scanner.close();
    }

    public Student getStudent(Default d, String email) {
        return d.getStudents()
                .values()
                .stream()
                .filter(s -> s.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    public void enrollMenu(Student student, HashMap<Integer, Courses> hmap, Scanner scanner) {
        if (student.getsPlan() == SubscriptionPlan.BasicPlan) {
            if (student.getEnrollments().size() >= 3) {
                System.out.println("The maximum amount of courses available for your plan has been reached");
                return;
            }
        }

        System.out.println("Select a course to enroll");

        hmap.forEach((k, v) -> {
            if (!student.isEnrolledIn(v) && v.getStatus() == Courses.Status.ACTIVE) {
                System.out.println(k + ". " + v.getTitle());
            }

        });

        int choice = (Integer) scanner.nextInt();

        Enrollments e1 = new Enrollments(student, hmap.get(choice));
        student.enroll(e1);
    }

    public void showEnrollments(Student student) {
        student.getEnrollments().forEach((v) -> {
            int k = student.getEnrollments().indexOf(v);
            System.out.println(k + ". " + v.getCourse().getTitle() + " " + v.getProgress() + "%");
        });
    }

    public void listCourses(HashMap<Integer,Courses> hmap) {
        hmap.forEach((k, v) -> {
            if (v.getStatus() == Status.ACTIVE) {
                System.out.println(k + ".  " + v.getTitle());
                System.out.println();
            }
        });
    }

    public void cancelEnrollment(Student student, Scanner scanner) {
        System.out.println("Select a course to cancel your enrollment: ");

        showEnrollments(student);

        int choice = scanner.nextInt();

        student.getEnrollments().remove(choice);
        System.out.println("You have successfully canceled the course enrollment");
        scanner.nextLine();
    }

    public void updateProgress(Student student, Scanner scanner) {
        System.out.println("Select the course to update the progress: ");
        showEnrollments(student);
        int choice = scanner.nextInt();

        Enrollments e1 = student.getEnrollments().get(choice);
        scanner.nextLine();
        System.out.println("Update the percentage of the course: ");
        int percentage = scanner.nextInt(); 
        e1.setProgress(percentage);
    }

    public void openTicket(Default d, Scanner scanner) {
        System.out.println("Title: ");
        String title = scanner.nextLine();
        System.out.println("Message: ");
        String message = scanner.nextLine();

        SupportTicket ticket = new SupportTicket(message, title);
        d.postTicket(ticket);
    }
}
