import javax.swing.JFrame;

public class StudentRegistrationTest {

    public static void main(String[] args) {

        StudentRegistration registration =
            new StudentRegistration();

        registration.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        registration.setSize(350, 500);
        registration.setLocationRelativeTo(null);
        registration.setVisible(true);
    }
}
