public class Main {

    public static void main(String[] args) {

        // DATA AWAL UNTUK DIURUTKAN (8 elemen)
        int[] data = {35, 17, 74, 39, 27, 97, 15, 59};

        System.out.println("=== DATA AWAL ===");
        printArray(data);

        // Salin array agar kedua algoritma memakai data yang sama
        int[] dataForMerge = data.clone();
        int[] dataForCount = data.clone();

        // --- MERGE SORT ---
        System.out.println("\n=== MERGE SORT (DESCENDING) ===");
        MergeSort.mergeSort(dataForMerge, 0, dataForMerge.length - 1);
        printArray(dataForMerge);

        // --- COUNTING SORT ---
        System.out.println("\n=== COUNTING SORT (DESCENDING) ===");
        dataForCount = CountingSort.countingSortDescending(dataForCount);
        printArray(dataForCount);

        // --- PERBANDINGAN KECEPATAN ---
        System.out.println("\n=== PERBANDINGAN WAKTU EKSEKUSI ===");
        Perbandingan.compareSpeed(data);
    }

    // Fungsi sederhana untuk mencetak array
    public static void printArray(int[] arr) {
        for (int n : arr) System.out.print(n + " ");
        System.out.println();
    }
}


/* ============================================================
 *                    CLASS MERGE SORT
 * ============================================================ */
class MergeSort {

    // Fungsi mergeSort bertugas untuk:
    // 1. Membagi array menjadi dua bagian (rekursif)
    // 2. Memanggil dirinya sendiri untuk mengurutkan masing-masing bagian
    // 3. Menggabungkan kembali dua bagian yang sudah terurut
    public static void mergeSort(int[] arr, int left, int right) {

        // Base case:
        // Jika left == right, artinya hanya ada 1 elemen → otomatis sudah terurut
        // Jadi rekursi berhenti.
        if (left < right) {

            // Hitung titik tengah untuk membagi array menjadi dua bagian
            // Misal left=0 dan right=7 → mid=3
            int mid = (left + right) / 2;

            // ================== PROSES PEMBAGIAN BAGIAN KIRI ==================
            // Memanggil mergeSort untuk mengurutkan elemen dari indeks left sampai mid
            // Ini seperti kita membagi array menjadi bagian lebih kecil
            mergeSort(arr, left, mid);

            // ================== PROSES PEMBAGIAN BAGIAN KANAN ==================
            // Memanggil mergeSort untuk mengurutkan elemen dari indeks mid+1 sampai right
            mergeSort(arr, mid + 1, right);

            // ================== PROSES PENGGABUNGAN ==================
            // Setelah kedua subbagian sudah diurutkan,
            // fungsi merge akan menggabungkan keduanya menjadi array yang terurut
            merge(arr, left, mid, right);
        }
    }

    // Fungsi merge bertugas untuk:
    // Menggabungkan dua bagian array yang sudah terurut
    // Bagian kiri   : arr[left ... mid]
    // Bagian kanan  : arr[mid+1 ... right]
    // Menggabungkan dengan aturan: ambil angka terbesar terlebih dahulu (descending)
    public static void merge(int[] arr, int left, int mid, int right) {

        // Hitung jumlah elemen di subarray kiri
        int n1 = mid - left + 1;

        // Hitung jumlah elemen di subarray kanan
        int n2 = right - mid;

        // Buat array sementara L dan R untuk menampung data sebelum digabung
        int[] L = new int[n1];
        int[] R = new int[n2];

        // ================== COPY ELEMENT KE ARRAY SEMENTARA L ==================
        // Menyalin elemen dari posisi left → mid ke array L
        for (int i = 0; i < n1; i++) {
            // arr[left + i] adalah elemen asli
            // L[i] adalah tempat penyimpanan sementara
            L[i] = arr[left + i];
        }

        // ================== COPY ELEMENT KE ARRAY SEMENTARA R ==================
        // Menyalin elemen dari posisi mid+1 → right ke array R
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        // Index untuk navigasi
        // i → index array L
        // j → index array R
        // k → index array utama arr (tempat menuliskan hasil penggabungan)
        int i = 0, j = 0, k = left;

        // ================== PROSES PENGGABUNGAN ==================
        // Mengambil elemen dari L dan R satu per satu,
        // lalu membandingkannya untuk menentukan mana yang lebih besar.
        // Yang lebih besar ditaruh dulu karena kita ingin urutan descending.
        while (i < n1 && j < n2) {

            // Jika elemen di L lebih besar atau sama → ambil dari L
            if (L[i] >= R[j]) {
                // Tulis elemen L ke array utama
                arr[k] = L[i];

                // Pindah ke elemen berikutnya di L
                i++;
            } else {
                // Jika elemen R lebih besar → ambil dari R
                arr[k] = R[j];

                // Pindah ke elemen berikutnya di R
                j++;
            }

            // Naikkan index array utama karena kita sudah menulis 1 elemen
            k++;
        }

        // ================== MASIH ADA SISA DI BAGIAN L ==================
        // Jika array kiri masih memiliki elemen tersisa, tulis semuanya ke arr
        // (karena sisanya sudah pasti terurut)
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // ================== MASIH ADA SISA DI BAGIAN R ==================
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}



/* ============================================================
 *                  CLASS COUNTING SORT
 * ============================================================ */
class CountingSort {

    // Fungsi counting sort untuk mengurutkan dari terbesar ke terkecil.
    // Counting sort bekerja dengan prinsip:
    // 1. Hitung berapa kali setiap angka muncul
    // 2. Menggunakan data tersebut untuk menyusun ulang array
    public static int[] countingSortDescending(int[] arr) {

        // ================== LANGKAH 1: CARI NILAI MAKSIMUM ==================
        // Alasannya:
        // Kita akan membuat array "count" yang panjangnya = nilai terbesar + 1
        // contohnya jika angka terbesar = 90 → array count akan berukuran 91
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {

            // Update nilai max jika ditemukan angka lebih besar
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // ================== LANGKAH 2: BUAT ARRAY COUNT ==================
        // index ke-i menunjukkan angka i
        // count[i] menunjukkan jumlah kemunculan angka i di array asli
        int[] count = new int[max + 1];

        // ================== LANGKAH 3: HITUNG KEMUNCULAN SETIAP ANGKA ==================
        // Contoh:
        // Jika angka 32 ada tiga kali → count[32] = 3
        for (int num : arr) {
            count[num]++;  // tambah 1 setiap kali angka muncul
        }

        // ================== LANGKAH 4: SUSUN ULANG ARRAY ==================
        // Kita menulis ulang array dari angka terbesar → terkecil
        int index = 0;  // posisi untuk menulis di array utama

        // Loop dari angka terbesar ke angka terkecil
        for (int i = max; i >= 0; i--) {

            // Jika count[i] > 0, berarti angka i muncul sejumlah count[i]
            while (count[i] > 0) {

                // Tulis angka i ke array utama
                arr[index] = i;

                // Pindah ke posisi berikutnya
                index++;

                // Kurangi hitungan kemunculan angka i
                count[i]--;
            }
        }

        return arr;

    }
}



/* ============================================================
 *               CLASS PERBANDINGAN KECEPATAN
 * ============================================================ */
class Perbandingan {

    public static void compareSpeed(int[] dataOriginal) {

        // Clone agar tidak saling mempengaruhi
        int[] arrMerge = dataOriginal.clone();
        int[] arrCount = dataOriginal.clone();

        // --- Waktu Merge Sort ---
        long startMerge = System.nanoTime();
        MergeSort.mergeSort(arrMerge, 0, arrMerge.length - 1);
        long endMerge = System.nanoTime();
        long mergeTime = endMerge - startMerge;

        // --- Waktu Counting Sort ---
        long startCount = System.nanoTime();
        CountingSort.countingSortDescending(arrCount);
        long endCount = System.nanoTime();
        long countTime = endCount - startCount;

        // Tampilkan hasil perbandingan
        System.out.println("Waktu Merge Sort     : " + mergeTime + " ns");
        System.out.println("Waktu Counting Sort  : " + countTime + " ns");

        // Tentukan yang tercepat
        if (mergeTime < countTime)
            System.out.println(">>> Merge Sort lebih cepat!");
        else if (countTime < mergeTime)
            System.out.println(">>> Counting Sort lebih cepat!");
        else
            System.out.println(">>> Keduanya sama cepat.");
    }
}
