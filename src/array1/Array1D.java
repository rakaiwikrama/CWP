package array1;

public class Array1D {

    public String getArrayInfo(int[] numbers) {
        // Buat StringBuilder untuk menampung elemen array
        StringBuilder sb = new StringBuilder();
        int sum = 0;

        // Loop untuk menambahkan setiap elemen ke string dan menghitung jumlah
        for (int i = 0; i < numbers.length; i++) {
            sb.append(numbers[i]);
            if (i < numbers.length - 1) {
                sb.append(" "); // tambahkan spasi antar angka
            }
            sum += numbers[i];
        }

        // Tambahkan baris baru dan hasil jumlah
        sb.append("\nSum: ").append(sum);

        // Kembalikan hasil dalam bentuk string
        return sb.toString();
    }
}
