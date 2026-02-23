public class CampusLifeApp {

    public static void main(String[] args) {

    }
    Course oop = new Course("OOP", "Dr. Lee", 6);
    Course math = new Course("Discrete Math", "Dr. Smith", 5);

    AssignmentTask task1 = new AssignmentTask("Lab 1", oop, 3, 1);
    AssignmentTask task2 = new AssignmentTask("Project", oop, 10, 7);
    AssignmentTask task3 = new AssignmentTask("Homework 1", math, 4, 2);
    AssignmentTask task4 = new AssignmentTask("Quiz prep", math, 2, 0);

}

