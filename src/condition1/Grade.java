package condition1;

public class Grade {

    public String getGrade(int score) { // menerima input skor
        if (score >= 90) { // batas bawah Grade A
            return "Grade: A"; // mengembalikan string Grade A
        } else if (score >= 75) {// batas bawah Grade B
            return "Grade: B";// mengembalikan string Grade B
        } else if (score >= 60) {// batas bawah Grade C
            return "Grade: C";// mengembalikan string Grade C
        } else {
            return "Grade: F";// mengembalikan string Grade F
        }
    }
}
