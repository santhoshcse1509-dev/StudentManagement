

import java.util.ArrayList;

public class StudentController {

    private ArrayList<Student> list = new ArrayList<>();
    private StudentView view;

    public StudentController(StudentView view) {
        this.view = view;
    }

    public void start() {

        int choice;

        do {
            choice = view.showMenu();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    view.showMessage("Exiting...");
                    break;

                default:
                    view.showMessage("Invalid Choice!");
            }

        } while (choice != 4);
    }

    private void addStudent() {
        int id = view.getId();
        String name = view.getName();

        list.add(new Student(id, name));
        view.showMessage("Student Added!");
    }

    private void viewStudents() {

        System.out.println("\n--- Student List ---");

        if (list.isEmpty()) {
            view.showMessage("No Students Found!");
            return;
        }

        for (Student s : list) {
            view.showStudent(s.getId(), s.getName());
        }
    }

    private void deleteStudent() {

        int id = view.getId();
        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                found = true;
                view.showMessage("Student Deleted!");
                break;
            }
        }

        if (!found) {
            view.showMessage("Student Not Found!");
        }
    }
}