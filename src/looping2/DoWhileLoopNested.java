package looping2;

public class DoWhileLoopNested {

    public String getNumberTriangle(int max) { // menerima input max
        StringBuilder result = new StringBuilder(); // untuk menyimpan hasil
        int i = 1; // inisialisasi baris

        if (max <= 0) { // jika max <= 0, kembalikan string kosong
            return ""; // kembalikan string kosong
        }

        do { // loop untuk setiap baris
            int j = 1; // inisialisasi kolom
            do { // loop untuk setiap kolom dalam baris
                result.append(j); // tambahkan angka j ke hasil
                j++; // increment kolom
            } while (j <= i); // lanjutkan sampai j > i
 
           if (i < max) { // tambahkan baris baru jika bukan baris terakhir
                result.append("\n");
            }

            i++;
        } while (i <= max);

        return result.toString();
    }
}
