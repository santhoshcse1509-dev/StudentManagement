

import java.util.Scanner;

public class StudentView {

    Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n===== STUDENT MENU =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Delete Student");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
        return sc.nextInt();
    }

    public int getId() {
        System.out.print("Enter Student ID: ");
        return sc.nextInt();
    }

    public String getName() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter Student Name: ");
        return sc.nextLine();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showStudent(int id, String name) {
        System.out.println("ID: " + id + " | Name: " + name);
    }
}