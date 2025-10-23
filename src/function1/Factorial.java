package function2;

public class Factorial {

    public int factorial(int n) { // menerima input angka n
        // Basis: jika n == 0, faktorial adalah 1
        if (n == 0) { // basis faktorial
            return 1;
        } // basis faktorial

        // Hitung faktorial secara iteratif
        int result = 1; // inisialisasi hasil
        for (int i = 1; i <= n; i++) { // loop dari 1 sampai n
            result *= i; // kalikan hasil dengan i
        }

        return result; // mengembalikan hasil faktorial
    }
}
