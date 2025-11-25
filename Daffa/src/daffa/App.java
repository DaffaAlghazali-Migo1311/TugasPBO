import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert Martin"),
            new Magazine("National Geographic", 2023, 12),
            new DigitalMedia("Data Science Series", 2021, 500, "MP4")
        };

        System.out.println("=== Sistem Perpustakaan Universitas Teknokrat Indonesia ===");
        System.out.println("Daftar Item:");
        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
        }

        System.out.print("\nPilih item (1-3): ");
        int pilih = sc.nextInt();
        Borrowable item = (Borrowable) items[pilih - 1];

        System.out.println("\nAksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan aksi: ");
        int aksi = sc.nextInt();

        if (aksi == 1) item.borrow();
        else if (aksi == 2) item.returnItem();
        else System.out.println("Aksi tidak valid.");

        sc.close();
    }
}
