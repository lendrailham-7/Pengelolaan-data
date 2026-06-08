import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    public static void simpanFile(ArrayList<Mahasiswa> data) {

        try {

            FileWriter writer =
                    new FileWriter("data_mahasiswa.txt");

            for (Mahasiswa m : data) {

                writer.write(
                        m.getNim() + ";" +
                        m.getNama() + ";" +
                        m.getNilai() + "\n"
                );
            }

            writer.close();

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {

            System.out.println("Gagal menyimpan file.");
        }
    }

    public static void bacaFile() {

        try {

            File file = new File("data_mahasiswa.txt");
            Scanner baca = new Scanner(file);

            System.out.println("\n===== DATA DARI FILE =====");

            while (baca.hasNextLine()) {

                String baris = baca.nextLine();

                String[] data = baris.split(";");

                System.out.println("NIM   : " + data[0]);
                System.out.println("Nama  : " + data[1]);
                System.out.println("Nilai : " + data[2]);
                System.out.println("-------------------------");
            }

            baca.close();

        } catch (IOException e) {

            System.out.println("File belum tersedia.");
        }
    }
}