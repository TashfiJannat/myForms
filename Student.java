import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Gender {
        MALE, FEMALE
    }

    private String firstName;
    private String email;
    private String address;
    private Gender gender;
    private String department;
    private String skills;

    public Student(String firstName, String email,
                   String address, Gender gender,
                   String department, String skills) {

        this.firstName = firstName;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.department = department;
        this.skills = skills;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public Gender getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public String getSkills() {
        return skills;
    }

    @Override
    public String toString() {
        return "First Name: " + firstName +
               "\nEmail: " + email +
               "\nAddress: " + address +
               "\nGender: " + gender +
               "\nDepartment: " + department +
               "\nSkills: " + skills;
    }
}