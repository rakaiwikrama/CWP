package condition1;

public class DayOfWeek {

    public String getDayName(int dayNumber) { // menerima input angka hari
        String dayName;

        // Implementasi menggunakan switch-case sesuai instruksi
        switch (dayNumber) { 
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Unknown";
        }

        return "Day: " + dayName; // mengembalikan string 
    } 
}
