package looping1;

public class ForLoop {

    public int getNumbersAndSum(int max) {
        int sum = 0;

        // Jika max <= 0, langsung kembalikan 0
        if (max <= 0) {
            return 0;
        }

        // Implementasi menggunakan for-loop sesuai instruksi
        for (int i = 1; i <= max; i++) { // loop dari 1 sampai max
            sum += i; // tambahkan i ke sum
        }

        return sum; // mengembalikan hasil jumlah
    }
}
