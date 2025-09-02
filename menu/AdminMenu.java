package academiadev.menu;

import academiadev.courses.Courses;
import academiadev.courses.Courses.Status;
import academiadev.courses.Enrollments;
import academiadev.helpers.*;
import academiadev.users.Student;
import academiadev.users.Student.SubscriptionPlan;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

public class AdminMenu {

    public void menu(Default d) {
        Scanner scanner = new Scanner(System.in);
        int choice = 5;
        do {
            System.out.println("1. Manage courses' status");
            System.out.println("2. Manage students plan");
            System.out.println("3. List available courses");
            System.out.println("4. Process tickets");
            System.out.println("5. Access records");
            System.out.println("6. Export data");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    courseMenu((HashMap<Integer, Courses>) d.getCourses(), scanner);
                    break;
                case 2:
                    studentMenu(d.getStudents(), scanner);
                    break;
                case 3:
                    listCourses((HashMap<Integer, Courses>) d.getCourses());
                    break;
                case 4:
                    processTicket(d.getTickets(), scanner);
                    break;
                case 5:
                    accessRecords(d, scanner);
                    break;
                case 6:
                    try { 
                      exportCSV(d, scanner);
                    } catch(Exception e) {
                      System.out.println(e);
                      break;
                    }
                default:
                    break;
            }
        } while (choice != 0);
        scanner.close();
    }

    public void courseMenu(HashMap<Integer, Courses> hmap, Scanner scanner) {
        System.out.println("Select course to edit");
        System.out.println();
        hmap.forEach((k, v) -> System.out.println(k + ". " + v.getTitle() + " " + v.getStatus()));
        System.out.println();
        Integer choice = scanner.nextInt();
        scanner.nextLine();

        System.out.println("1. Set Active");
        System.out.println("2. Set Inactive");

        int onoff = scanner.nextInt();
        if (onoff == 1) {
            hmap.get(choice).setStatus(Status.ACTIVE);
        } else if (onoff == 2) {
            hmap.get(choice).setStatus(Status.INACTIVE);
        }
    }

    public void studentMenu(HashMap<Integer, Student> hmap, Scanner scanner) {
        System.out.println("Select student to alter plan");
        System.out.println();
        hmap.forEach((k, v) -> {
            if (!v.getPrivilege()) {
                System.out.println(k + ". " + v.getName() + " " + v.getsPlan());
                System.out.println();
            }
        });

        Integer choice = scanner.nextInt();
        scanner.nextLine();

        System.out.println("1. Set BasicPlan");
        System.out.println("2. Set PremiumPlan");

        int onoff = scanner.nextInt();
        if (onoff == 1) {
            hmap.get(choice).setsPlan(SubscriptionPlan.BasicPlan);
        } else if (onoff == 2) {
            hmap.get(choice).setsPlan(SubscriptionPlan.PremiumPlan);
        }
    }

    public void listCourses(HashMap<Integer, Courses> hmap) {
        hmap.forEach((k, v) -> {
            if (v.getStatus() == Status.ACTIVE) {
                System.out.println(k + ".  " + v.getTitle());
                System.out.println();
            }
        });
    }

    public void processTicket(Queue<SupportTicket> queue, Scanner scanner) {
        SupportTicket ticket = queue.peek();
        System.out.println("Title: " + ticket.getTitle());
        System.out.println("Message: " + ticket.getMessage());
        System.out.println("\n1. Remove ticket");

        int onoff = scanner.nextInt();
        if (onoff == 1) {
            queue.poll();
        }
    }

    public void accessRecords(Default d, Scanner scanner) {
        System.out.print("Difficulty level of courses to access: ");
        String difficulty = scanner.nextLine();

        System.out.println("\nCourses: ");
        TreeMap<Integer, Courses> courses = (TreeMap<Integer, Courses>) d.getCourses();
        courses.forEach((k, v) -> {
            if (v.getDifficultyLevel() == Courses.DifficultyLevels.valueOf(difficulty)) {
                System.out.println(v.getTitle());
            }
        });

        System.out.println("\nInstructors:");
        TreeSet<String> instructors = new TreeSet<>();
        courses.forEach((k, v) -> {
            if (v.getStatus() == Status.ACTIVE) {
                instructors.add(v.getInstructorName());
            }
        });
        for (String i : instructors) {
            System.out.println(i);
        }

        System.out.println("\nStudents:");
        HashMap<Integer, Student> students = d.getStudents();
        students.forEach((k, v) -> {
            if (v.getsPlan() == Student.SubscriptionPlan.BasicPlan) {
                System.out.println(v.getName());
            }
        });
        students.forEach((k, v) -> {
            if (v.getsPlan() == Student.SubscriptionPlan.PremiumPlan) {
                System.out.println(v.getName());
            }
        });

        System.out.print("\nAverage progress: ");
        double progress;
        progress = students.values().stream()
                .flatMap(user -> user.getEnrollments().stream())
                .mapToDouble(Enrollments::getProgress)
                .average()
                .orElse(0);
        System.out.println(String.format("%.1f", progress));

        System.out.println("\nStudent with the highest number of enrollments: ");
        Student student = mostEnrollmentsStudent((List<Student>) students.values())
                .orElse(null);
        System.out.println(student.getName());
    }

    private void exportCSV(Default d, Scanner scanner) throws IllegalAccessException {
        GenericCsvExporter csvExporter = new GenericCsvExporter();
        Student student = new Student();
        String csv = csvExporter.getCsv(d, student);
        System.out.println(csv);
    }

    private static Optional<Student> mostEnrollmentsStudent(List<Student> students) {
        return students.stream()
                .max(Comparator.comparingInt(student -> student.getEnrollments().size()));
    }
}
