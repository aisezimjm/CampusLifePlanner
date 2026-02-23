public class AssignmentTask {

    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;
    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

}
