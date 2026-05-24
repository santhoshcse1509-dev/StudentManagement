// Removed package-specific imports to avoid unresolved import errors.
// Ensure StudentController and StudentView are in the same source package or
// adjust the package declarations/imports accordingly.

public class Main {

    public static void main(String[] args) {

        StudentView view = new StudentView();
        StudentController controller = new StudentController(view);

        controller.start();
    }
}