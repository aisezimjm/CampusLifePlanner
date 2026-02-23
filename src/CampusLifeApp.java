public class CampusLifeApp {

    public static void main(String[] args) {


        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Smith", 5);

        AssignmentTask task1 = new AssignmentTask("Lab 1", oop, 3, 1);
        AssignmentTask task2 = new AssignmentTask("Project", oop, 10, 7);
        AssignmentTask task3 = new AssignmentTask("Homework 1", math, 4, 2);
        AssignmentTask task4 = new AssignmentTask("Quiz prep", math, 2, 0);
        StudySession s1 = new StudySession(oop, 90);
        StudySession s2 = new StudySession(oop, 120);
        StudySession s3 = new StudySession(math, 60);

        System.out.println("Courses:");
        System.out.println(oop);
        System.out.println(math);

        System.out.println("\nAssignments:");
        System.out.println(task1);
        System.out.println(task2);
        System.out.println(task3);
        System.out.println(task4);

        int totalRemaining = 0;

        AssignmentTask[] tasks = {task1, task2, task3, task4};

        System.out.println("\nChecking urgent tasks:");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println("URGENT -> " + t);
            }

            if (!t.isCompleted()) {
                totalRemaining += t.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining hours: " + totalRemaining);

        task1.markCompleted();

        System.out.println("\nAfter marking one completed:");
        System.out.println(task1);


    }

}

