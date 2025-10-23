package condition2;

public class NestedSwitch {

    public String getSelection(int category, int choice) { // menerima input kategori dan pilihan
        switch (category) { // kategori 1 untuk minuman, kategori 2 untuk makanan
            case 1: // Drink
                switch (choice) { // pilihan minuman
                    case 1:
                        return category + ", You selected: Water"; // pilihan Air
                    case 2:
                        return category + ", You selected: Coffee"; // pilihan Kopi
                    case 3:
                        return category + ", You selected: Tea"; // pilihan Teh
                    default: // pilihan tidak valid
                        return category + ", Invalid drink choice";
                }
            case 2: // Food
                switch (choice) { // pilihan makanan
                    case 1: // Pizza
                        return category + ", You selected: Pizza"; // pilihan Pizza
                    case 2: // Burger
                        return category + ", You selected: Burger"; // pilihan Burger
                    case 3: // Pasta
                        return category + ", You selected: Pasta"; // pilihan Pasta
                    default: // pilihan tidak valid
                        return category + ", Invalid food choice";
                }
            default: // kategori tidak valid
                return category + ", Invalid category"; // mengembalikan string
        }
    }
}
