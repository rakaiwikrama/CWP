package identifier;

public class StudentInfo {
    public String showStudentInfo(String name, int age, double gpa) { // menerima input nama, umur, dan IPK
        String result = "Name: " + name + "\n" + // menggabungkan informasi menjadi satu string
                        "Age : " + age + "\n" + // umur
                        "GPA : " + gpa + "\n"; // IPK
        return result; // mengembalikan string hasil
    }
}
