import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Pemain[] dataTimA = {
            new Pemain("Tim A", 1, 168, 50), new Pemain("Tim A", 2, 170, 60),
            new Pemain("Tim A", 3, 165, 56), new Pemain("Tim A", 4, 168, 55),
            new Pemain("Tim A", 5, 172, 60), new Pemain("Tim A", 6, 170, 70),
            new Pemain("Tim A", 7, 169, 66), new Pemain("Tim A", 8, 165, 56),
            new Pemain("Tim A", 9, 171, 72), new Pemain("Tim A", 10, 166, 56)
        };

        Pemain[] dataTimB = {
            new Pemain("Tim B", 1, 170, 66), new Pemain("Tim B", 2, 167, 60),
            new Pemain("Tim B", 3, 165, 59), new Pemain("Tim B", 4, 166, 58),
            new Pemain("Tim B", 5, 168, 58), new Pemain("Tim B", 6, 175, 71),
            new Pemain("Tim B", 7, 172, 68), new Pemain("Tim B", 8, 171, 68),
            new Pemain("Tim B", 9, 168, 65), new Pemain("Tim B", 10, 169, 60)
        };

        System.out.println("==================== SOAL 1 ====================");
        
        Pemain[] gabungan = new Pemain[dataTimA.length + dataTimB.length];
        System.arraycopy(dataTimA, 0, gabungan, 0, dataTimA.length);
        System.arraycopy(dataTimB, 0, gabungan, dataTimA.length, dataTimB.length);

        System.out.println("\n1.a. Gabungan Tim Berdasarkan Tinggi Badan (Ascending):");
        bubbleSort(gabungan, true, true);
        cetakArray(gabungan);

        System.out.println("\n1.a. Gabungan Tim Berdasarkan Tinggi Badan (Descending):");
        bubbleSort(gabungan, true, false);
        cetakArray(gabungan);

        System.out.println("\n1.b. Gabungan Tim Berdasarkan Berat Badan (Ascending):");
        bubbleSort(gabungan, false, true);
        cetakArray(gabungan);

        System.out.println("\n1.b. Gabungan Tim Berdasarkan Berat Badan (Descending):");
        bubbleSort(gabungan, false, false);
        cetakArray(gabungan);

        System.out.println("\n1.c. Nilai Maksimum dan Minimum:");
        cariMinMax(dataTimA, "Tim A");
        cariMinMax(dataTimB, "Tim B");

        Pemain[] dataTimC = new Pemain[dataTimB.length];
        System.arraycopy(dataTimB, 0, dataTimC, 0, dataTimB.length);
        System.out.println("\n1.d. Data Tim C (Hasil Copy dari Tim B):");
        cetakArray(dataTimC);


        System.out.println("\n==================== SOAL 2 ====================");

        ArrayList<Pemain> listTimA = new ArrayList<>();
        ArrayList<Pemain> listTimB = new ArrayList<>();
        for (Pemain p : dataTimA) listTimA.add(p);
        for (Pemain p : dataTimB) listTimB.add(p);

        listTimB.sort(Comparator.comparingInt(Pemain::getTinggi));
        System.out.println("\n2.b. Pencarian Tinggi Badan di Tim B:");
        System.out.println("Jumlah pemain tinggi 168 cm: " + hitungBinarySearch(listTimB, 168, true));
        System.out.println("Jumlah pemain tinggi 160 cm: " + hitungBinarySearch(listTimB, 160, true));

        listTimA.sort(Comparator.comparingInt(Pemain::getBerat));
        System.out.println("\n2.c. Pencarian Berat Badan di Tim A:");
        System.out.println("Jumlah pemain berat 56 kg: " + hitungBinarySearch(listTimA, 56, false));
        System.out.println("Jumlah pemain berat 53 kg: " + hitungBinarySearch(listTimA, 53, false));

        System.out.println("\n2.d. Cek Kesamaan Antara Tim A dan Tim B:");
        cekKesamaanTim(listTimA, listTimB);
    }

    public static void bubbleSort(Pemain[] arr, boolean berdasarkanTinggi, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int val1 = berdasarkanTinggi ? arr[j].getTinggi() : arr[j].getBerat();
                int val2 = berdasarkanTinggi ? arr[j + 1].getTinggi() : arr[j + 1].getBerat();

                boolean kondisi = ascending ? (val1 > val2) : (val1 < val2);
                if (kondisi) {
                    Pemain temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void cariMinMax(Pemain[] arr, String namaTim) {
        int maxTinggi = arr[0].getTinggi(), minTinggi = arr[0].getTinggi();
        int maxBerat = arr[0].getBerat(), minBerat = arr[0].getBerat();

        for (Pemain p : arr) {
            if (p.getTinggi() > maxTinggi) maxTinggi = p.getTinggi();
            if (p.getTinggi() < minTinggi) minTinggi = p.getTinggi();
            if (p.getBerat() > maxBerat) maxBerat = p.getBerat();
            if (p.getBerat() < minBerat) minBerat = p.getBerat();
        }
        System.out.println(namaTim + " -> Tinggi Max: " + maxTinggi + " cm, Min: " + minTinggi + " cm");
        System.out.println(namaTim + " -> Berat  Max: " + maxBerat + " kg, Min: " + minBerat + " kg");
    }

    public static void cetakArray(Pemain[] arr) {
        for (Pemain p : arr) {
            System.out.println(p);
        }
    }

    public static int binarySearchAwal(ArrayList<Pemain> list, int target, boolean cariTinggi) {
        int low = 0, high = list.size() - 1;
        int hasilIdx = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int nilaiMid = cariTinggi ? list.get(mid).getTinggi() : list.get(mid).getBerat();

            if (nilaiMid == target) {
                hasilIdx = mid;
                high = mid - 1;
            } else if (nilaiMid < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return hasilIdx;
    }

    public static int hitungBinarySearch(ArrayList<Pemain> list, int target, boolean cariTinggi) {
        int idxAwal = binarySearchAwal(list, target, cariTinggi);
        if (idxAwal == -1) return 0;

        int count = 0;
        for (int i = idxAwal; i < list.size(); i++) {
            int nilai = cariTinggi ? list.get(i).getTinggi() : list.get(i).getBerat();
            if (nilai == target) count++;
            else break;
        }
        return count;
    }

    public static void cekKesamaanTim(ArrayList<Pemain> listA, ArrayList<Pemain> listB) {
        boolean adaSamaTinggi = false;
        boolean adaSamaBerat = false;

        ArrayList<Integer> tinggiB = new ArrayList<>();
        ArrayList<Integer> beratB = new ArrayList<>();
        for (Pemain p : listB) {
            tinggiB.add(p.getTinggi());
            beratB.add(p.getBerat());
        }
        Collections.sort(tinggiB);
        Collections.sort(beratB);

        for (Pemain pA : listA) {
            if (Collections.binarySearch(tinggiB, pA.getTinggi()) >= 0) {
                adaSamaTinggi = true;
            }
            if (Collections.binarySearch(beratB, pA.getBerat()) >= 0) {
                adaSamaBerat = true;
            }
        }

        System.out.println("Apakah ada pemain dengan Tinggi Badan yang sama? " + (adaSamaTinggi ? "Ada" : "Tidak"));
        System.out.println("Apakah ada pemain dengan Berat Badan yang sama? " + (adaSamaBerat ? "Ada" : "Tidak"));
    }
}