package array2;

public class Array2D {

    public String getMatrixInfo(int[][] matrix) {
        int count = 0;
        int total = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < matrix.length; i++) { // untuk setiap baris
            sb.append("Row ").append(i + 1).append(": "); // label baris
            for (int j = 0; j < matrix[i].length; j++) { // untuk setiap kolom
                int value = matrix[i][j]; //ambil nilai
                // Tambahkan nilai + tanda ganjil/genap (O/E)
                if (value % 2 == 0) { // genap
                    sb.append(value).append("E ");
                } else { // ganjil
                    sb.append(value).append("O ");
                }
                total += value;
                count++; // hitung jumlah elemen
            }
            sb.append("\n"); // baris baru setiap row
        }

        double average = (double) total / count; // hitung rata-rata
        sb.append("Total: ").append(total).append("\n "); // tambahkan total
        sb.append("Average: ").append(average); // tambahkan rata-rata

        return sb.toString();
    }
}
