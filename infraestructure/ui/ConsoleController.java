package infraestructure.ui;

import application.usecases.*;
import domain.entities.*;
import domain.exceptions.EnrollmentException;

public class ConsoleController {

    private AnswerTicketUseCase answerTicketUseCase;
    private AuthenticationUseCase authenticationUseCase;
    private CancelEnrollmentUseCase cancelEnrollmentUseCase;
    private EnrollInCourseUseCase enrollInCourseUseCase;
    private EnrollStudentUseCase enrollStudentUseCase;
    private GenerateCoursesReportByLevelUseCase generateCoursesReportByLevelUseCase;
    private ListDisponibleCoursesUseCase listDisponibleCoursesUseCase;
    private ManageCourseStatusUseCase manageCourseStatusUseCase;
    private OpenTicketUseCase openTicketUseCase;
    private SaveUserUseCase saveUserUseCase;
    private UpdateProgressUseCase updateProgressUseCase;
    private VerifyEnrollmentsUseCase verifyEnrollmentsUseCase;

    private ConsoleView consoleView;

    public ConsoleController(AnswerTicketUseCase answerTicketUseCase, AuthenticationUseCase authenticationUseCase,
            CancelEnrollmentUseCase cancelEnrollmentUseCase,
            EnrollInCourseUseCase enrollInCourseUseCase, EnrollStudentUseCase enrollStudentUseCase,
            GenerateCoursesReportByLevelUseCase generateCoursesReportByLevelUseCase,
            ListDisponibleCoursesUseCase listDisponibleCoursesUseCase,
            ManageCourseStatusUseCase manageCourseStatusUseCase, OpenTicketUseCase openTicketUseCase,
            SaveUserUseCase saveUserUseCase,
            UpdateProgressUseCase updateProgressUseCase, VerifyEnrollmentsUseCase verifyEnrollmentsUseCase,
            ConsoleView consoleView) {
        this.answerTicketUseCase = answerTicketUseCase;
        this.authenticationUseCase = authenticationUseCase;
        this.cancelEnrollmentUseCase = cancelEnrollmentUseCase;
        this.enrollInCourseUseCase = enrollInCourseUseCase;
        this.enrollStudentUseCase = enrollStudentUseCase;
        this.generateCoursesReportByLevelUseCase = generateCoursesReportByLevelUseCase;
        this.listDisponibleCoursesUseCase = listDisponibleCoursesUseCase;
        this.manageCourseStatusUseCase = manageCourseStatusUseCase;
        this.openTicketUseCase = openTicketUseCase;
        this.saveUserUseCase = saveUserUseCase;
        this.updateProgressUseCase = updateProgressUseCase;
        this.verifyEnrollmentsUseCase = verifyEnrollmentsUseCase;

        this.consoleView = consoleView;
    }

    public void start() {
        consoleView.showInitialMenu();
        
    }

    private void answerTicket() {
        answerTicketUseCase.execute();
    }

    private void authenticate(String email) {
        authenticationUseCase.execute(email);
    }

    private void cancelEnrollment(Enrollment enrollment) {
        cancelEnrollmentUseCase.execute(enrollment);
    }

    private void enrollInCourse(Student student, Course course) {
        try {
            enrollInCourseUseCase.execute(student, course);
        } catch (EnrollmentException e) {
            e.getMessage();
        }
    }

    private void enrollStudent(Student student) {
        enrollStudentUseCase.execute(student);
    }

    private void generateCoursesReportByLevel() {
        generateCoursesReportByLevelUseCase.execute();
    }

    private void listDisponibleCourses() {
        listDisponibleCoursesUseCase.execute();
    }

    private void manageCourseStatus(Course course) {
        manageCourseStatusUseCase.execute(course);
    }

    private void openTicket(SupportTicket ticket) {
        openTicketUseCase.execute(ticket);
    }

    private void saveUser(User user) {
        saveUserUseCase.execute(user);
    }

    private void updateProgress(Enrollment enrollment, int value) {
        try {
            updateProgressUseCase.execute(enrollment, value);
        } catch (EnrollmentException e) {
            e.getMessage();
        }
    }

    private void verifyEnrollments(Student student) {
        verifyEnrollmentsUseCase.execute(student);
    }
}
