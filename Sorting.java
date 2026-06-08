import java.util.ArrayList;

public class Sorting {

    public static void insertionSort(ArrayList<Mahasiswa> data) {

        for (int i = 1; i < data.size(); i++) {

            Mahasiswa key = data.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    data.get(j).getNilai() > key.getNilai()) {

                data.set(j + 1, data.get(j));
                j--;
            }

            data.set(j + 1, key);
        }
    }
}