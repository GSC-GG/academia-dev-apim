package academiadev.helpers;

import academiadev.courses.Courses;
import academiadev.courses.Courses.DifficultyLevels;
import academiadev.courses.Courses.Status;
import academiadev.users.Admin;
import academiadev.users.Student;
import academiadev.users.Student.SubscriptionPlan;
import academiadev.users.User;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class Default {

   private HashMap<Integer, User> users = new HashMap<>();

   public HashMap<Integer, User> getUsers() {
      return users;
   }


   private HashMap<Integer, Student> students = new HashMap<>();

   public HashMap<Integer, Student> getStudents() {
      return students;
   }

   private Queue<SupportTicket> tickets = new LinkedList<>();

   public Queue<SupportTicket> getTickets() {
      return tickets;
   }

   public void postTicket(SupportTicket ticket) {
      this.tickets.add(ticket);
   }

   private Map<Integer, Courses> courses = new HashMap<>();
   public Map<Integer, Courses> getCourses() {
      return courses;
   }

   public void Start() {
      Student student1 = new Student("Nathan", "nathan@gmail.com", SubscriptionPlan.BasicPlan);
      Student student2 = new Student("Guilherme", "gui@gmail.com", SubscriptionPlan.PremiumPlan);

      users.put(1, student1);
      users.put(2, student2);
      students.put(1, student1);
      students.put(2, student2);
      Admin admin1 = new Admin("Julia", "ju@gmail.com");
      users.put(3, admin1);

      Courses course1 = new Courses("FullStack", "FullStack web development", "Bozo", 80, DifficultyLevels.INTERMEDIATE,
            Status.ACTIVE);
      Courses course2 = new Courses("Systems development", "Systems development using low-level C", "Tsar", 120,
            DifficultyLevels.ADVANCED, Status.ACTIVE);
      Courses course3 = new Courses("FrontEnd", "FrontEnd web development", "Bozo", 40, DifficultyLevels.BEGINNER,
            Status.ACTIVE);
      Courses course4 = new Courses("IoT", "Internet of Things", "Tsar", 80, DifficultyLevels.ADVANCED, Status.INACTIVE);

      courses.put(1, course1);
      courses.put(2, course2);
      courses.put(3, course3);
      courses.put(4, course4);
   }
}
