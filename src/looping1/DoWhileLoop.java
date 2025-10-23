package looping1;

public class DoWhileLoop {

    public int getOddNumbersAndSum(int max) {
        int i = 1;       // mulai dari 1 (bilangan ganjil pertama)
        int sum = 0;     // untuk menyimpan jumlah bilangan ganjil

        // Jika max <= 0, langsung kembalikan 0
        if (max <= 0) {
            return 0;
        }

        // Gunakan do-while sesuai instruksi
        do {
            if (i % 2 != 0) {  // cek apakah ganjil
                sum += i;
            }
            i++;
        } while (i <= max);

        return sum;
    }
}
