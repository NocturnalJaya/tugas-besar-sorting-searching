
package id.jaya.sortingsearching;

public final class SearchingAlgorithms {
    private SearchingAlgorithms() {
    }

    /**
     * LINEAR SEARCH
     * Satu perbandingan dihitung setiap kali
     * elemen array diperiksa terhadap target.
     */
    public static SearchResult linearSearch(int[] data, int target) {
        long comparisons = 0;

        for (int i = 0; i < data.length; i++) {
            comparisons++;

            if (data[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }

        return new SearchResult(-1, comparisons);
    }

    /**
     * INTERPOLATION SEARCH
     * Prasyarat: array harus terurut ascending.
     *
     * Penghitungan:
     * - Pemeriksaan batas bawah: dihitung.
     * - Pemeriksaan batas atas: dihitung.
     * - Pemeriksaan posisi probe: dihitung.
     * - Perbandingan indeks: tidak dihitung.
     * - Perbandingan dua elemen array: tidak dihitung.
     */
    public static SearchResult interpolationSearch(int[] data, int target) {
        long comparisons = 0;
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {

            // Periksa batas bawah
            comparisons++;
            if (target < data[low]) {
                return new SearchResult(-1, comparisons);
            }

            // Jika hanya tersisa satu elemen
            if (low == high) {
                comparisons++;

                if (data[low] == target) {
                    return new SearchResult(low, comparisons);
                }

                return new SearchResult(-1, comparisons);
            }

            // Periksa batas atas
            comparisons++;
            if (target > data[high]) {
                return new SearchResult(-1, comparisons);
            }

            // Jika semua elemen pada rentang aktif sama
            if (data[low] == data[high]) {
                return new SearchResult(low, comparisons);
            }

            // Menghitung perkiraan posisi target
            long numerator = (long) (target - data[low]) * (high - low);

            long denominator = data[high] - data[low];

            int pos = low + (int) (numerator / denominator);

            // Memastikan posisi probe berada dalam rentang
            if (pos < low) {
                pos = low;
            } else if (pos > high) {
                pos = high;
            }

            // Periksa nilai pada posisi probe
            comparisons++;

            if (data[pos] == target) {
                return new SearchResult(pos, comparisons);
            }

            // Tentukan arah pencarian
            comparisons++;

            if (data[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return new SearchResult(-1, comparisons);
    }

    // Menyimpan indeks hasil pencarian dan jumlah perbandingan
    public static final class SearchResult {
        private final int index;
        private final long comparisons;

        public SearchResult(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }

        public int getIndex() {
            return index;
        }

        public long getComparisons() {
            return comparisons;
        }
    }
}
