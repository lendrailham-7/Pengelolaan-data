import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Mahasiswa> data = new ArrayList<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       System.out.print("Masukkan jumlah mahasiswa : ");
int jumlah = input.nextInt();
input.nextLine();

for (int i = 0; i < jumlah; i++) {

    System.out.println("\nData Mahasiswa ke-" + (i + 1));

    System.out.print("NIM   : ");
    String nim = input.nextLine();

    System.out.print("Nama  : ");
    String nama = input.nextLine();

    System.out.print("Nilai : ");
    double nilai = input.nextDouble();
    input.nextLine();

    data.add(new Mahasiswa(nim, nama, nilai));
}

        int pilih;

        do {

            System.out.println("\n================================");
            System.out.println("APLIKASI NILAI MAHASISWA");
            System.out.println("================================");
            System.out.println("1. Tampilkan Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Hapus Data");
            System.out.println("4. Edit Data");
            System.out.println("5. Cari Mahasiswa");
            System.out.println("6. Urutkan Nilai");
            System.out.println("7. Nilai Tertinggi");
            System.out.println("8. Simpan File");
            System.out.println("9. Baca File");
            System.out.println("0. Keluar");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    tampilkanData();
                    break;

                case 2:
                    tambahData(input);
                    break;

                case 3:
                    hapusData(input);
                    break;

                case 4:
                    editData(input);
                    break;

                case 5:
                    cariData(input);
                    break;

                case 6:
                    Sorting.insertionSort(data);
                    System.out.println("Data berhasil diurutkan.");
                    tampilkanData();
                    break;

                case 7:
                    nilaiTertinggi();
                    break;

                case 8:
                    FileManager.simpanFile(data);
                    break;

                case 9:
                    FileManager.bacaFile();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (pilih != 0);

        input.close();
    }

    public static void tampilkanData() {

        System.out.println("\n===== DATA MAHASISWA =====");

        System.out.printf("%-5s %-10s %-15s %-10s\n",
                "No", "NIM", "Nama", "Nilai");

        for (int i = 0; i < data.size(); i++) {

            Mahasiswa m = data.get(i);

            System.out.printf("%-5d %-10s %-15s %-10.2f\n",
                    i + 1,
                    m.getNim(),
                    m.getNama(),
                    m.getNilai());
        }
    }

    public static void tambahData(Scanner input) {

        System.out.print("NIM : ");
        String nim = input.nextLine();

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("Nilai : ");
        double nilai = input.nextDouble();
        input.nextLine();

        data.add(new Mahasiswa(nim, nama, nilai));

        System.out.println("Data berhasil ditambahkan.");
    }

    public static void hapusData(Scanner input) {

        System.out.print("Masukkan NIM : ");
        String cari = input.nextLine();

        for (int i = 0; i < data.size(); i++) {

            if (data.get(i).getNim().equals(cari)) {

                data.remove(i);

                System.out.println("Data berhasil dihapus.");
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }

    public static void editData(Scanner input) {

        System.out.print("Masukkan NIM : ");
        String cari = input.nextLine();

        for (Mahasiswa m : data) {

            if (m.getNim().equals(cari)) {

                System.out.print("Nama Baru : ");
                m.setNama(input.nextLine());

                System.out.print("Nilai Baru : ");
                m.setNilai(input.nextDouble());
                input.nextLine();

                System.out.println("Data berhasil diubah.");
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }

    public static void cariData(Scanner input) {

        System.out.print("Masukkan Nama : ");
        String target = input.nextLine();

        for (Mahasiswa m : data) {

            if (m.getNama().equalsIgnoreCase(target)) {

                System.out.println("\n===== DATA DITEMUKAN =====");
                System.out.println("NIM   : " + m.getNim());
                System.out.println("Nama  : " + m.getNama());
                System.out.println("Nilai : " + m.getNilai());
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }

    public static void nilaiTertinggi() {

        if (data.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }

        Mahasiswa tertinggi = data.get(0);

        for (Mahasiswa m : data) {

            if (m.getNilai() > tertinggi.getNilai()) {
                tertinggi = m;
            }
        }

        System.out.println("\n===== NILAI TERTINGGI =====");
        System.out.println("NIM   : " + tertinggi.getNim());
        System.out.println("Nama  : " + tertinggi.getNama());
        System.out.println("Nilai : " + tertinggi.getNilai());
    }
}