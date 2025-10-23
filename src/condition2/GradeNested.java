package condition2;

public class GradeNested {

    public String getGradeInfo(String subject, int score) {
        String grade;
        String resultSubject;

        // Implementasi menggunakan if-else sesuai instruksi
        if (subject.equalsIgnoreCase("Math")) {// untuk subject Math
            resultSubject = "Math";
            // Nested if-else untuk menentukan grade
            if (score >= 90) { // batas bawah Grade A
                grade = "A"; // Grade A untuk Math
            } else if (score >= 75 && score <= 89) {
                grade = "B";
            } else {
                grade = "C";
            }
        } else if (subject.equalsIgnoreCase("English")) { // untuk subject English
            resultSubject = "English";
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70 && score <= 84) { // batas bawah Grade B
                grade = "B";
            } else {
                grade = "C";
            }
        } else {
            // Untuk subject selain Math/English 
            resultSubject = "Unknown"; 
            grade = "N/A";
        }

        return "Subject: " + resultSubject + ", Grade: " + grade; // mengembalikan string
    }
}
