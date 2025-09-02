
package academiadev.courses;

//adicionar validacao
public class Courses {

    public DifficultyLevels getDifficultyLevel() {
        return difficultyLevel;
    }
    public enum DifficultyLevels {
        BEGINNER, INTERMEDIATE, ADVANCED;
    }

    public enum Status {
        ACTIVE, INACTIVE;
    }

    private String title;

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    private String description;

    private String instructorName;

    public String getInstructorName() {
        return this.instructorName;
    }

    private int durationInHours;

    private DifficultyLevels difficultyLevel;
    private Status status;
    
    public void setStatus(Status status) {
        this.status = status;
    }

    public Courses(String title, String description, String instructorName, int durationInHours,
            DifficultyLevels difficultyLevel, Status status) {
        this.title = title;
        this.description = description;
        this.instructorName = instructorName;
        this.durationInHours = durationInHours;
        this.difficultyLevel = difficultyLevel;
        this.status = status;
    }

  


}