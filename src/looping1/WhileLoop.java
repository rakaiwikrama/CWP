package looping1;

public class WhileLoop {

    public int getEvenNumbersAndSum(int max) {
        int i = 1;      // mulai dari 1
        int sum = 0;    // variabel untuk menampung jumlah bilangan genap

        // Jika max <= 0, langsung kembalikan 0
        if (max <= 0) {
            return 0;
        }

        // Implementasi menggunakan while sesuai instruksi
        while (i <= max) {
            if (i % 2 == 0) { // cek apakah genap
                sum += i;
            }
            i++;
        }

        return sum; // mengembalikan hasil jumlah
    }
}
