
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class ReadFile {

    private static final String FILE_NAME = "students.ser";

    private static ObjectOutputStream output;
    private static ObjectInputStream input;

    // Save student records
    public static boolean saveStudent(Student student) {

        ArrayList<Student> students = readStudents();

        students.add(student);

        try {

            // Open file for output
            output = new ObjectOutputStream(
                Files.newOutputStream(Paths.get(FILE_NAME))
            );

            // Write each Student object separately
            for (Student record : students) {

                output.writeObject(record);
            }

            closeOutputFile();

            System.out.println("Student saved successfully!");

            return true;
        }
        catch (IOException ioException) {

            System.err.println(
                "Error writing to file: " +
                ioException.getMessage()
            );

            return false;
        }
    }

    // Read student records
    public static ArrayList<Student> readStudents() {

        ArrayList<Student> students = new ArrayList<>();

        if (!Files.exists(Paths.get(FILE_NAME))) {
            return students;
        }

        openFile();

        if (input == null) {
            return students;
        }

        try {

            while (true) {

                // Read and deserialize Student object
                Student record =
                    (Student) input.readObject();

                students.add(record);
            }
        }
        catch (EOFException endOfFileException) {

            System.out.println("End of file reached.");
        }
        catch (ClassNotFoundException classNotFoundException) {

            System.err.println("Invalid object type.");
        }
        catch (IOException ioException) {

            System.err.println(
                "Error reading file: " +
                ioException.getMessage()
            );
        }

        closeInputFile();

        return students;
    }

    // Open file for input
    public static void openFile() {

        try {

            input = new ObjectInputStream(
                Files.newInputStream(Paths.get(FILE_NAME))
            );
        }
        catch (IOException ioException) {

            System.err.println("Error opening file.");

            input = null;
        }
    }

    // Close output file
    public static void closeOutputFile() {

        try {

            if (output != null) {
                output.close();
            }
        }
        catch (IOException ioException) {

            System.err.println("Error closing output file.");
        }
    }

    // Close input file
    public static void closeInputFile() {

        try {

            if (input != null) {
                input.close();
            }
        }
        catch (IOException ioException) {

            System.err.println("Error closing input file.");
        }
    }

    // Display saved student records
    public static void displayStudents() {

        ArrayList<Student> students = readStudents();

        if (students.isEmpty()) {

            System.out.println("No student records found!");

            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student record : students) {

            System.out.println("\n" + record);

            System.out.println("--------------------------");
        }
    }

    // Main method to read saved records
    public static void main(String[] args) {

        displayStudents();
    }
}

