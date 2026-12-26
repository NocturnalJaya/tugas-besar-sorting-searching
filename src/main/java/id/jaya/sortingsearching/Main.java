package id.jaya.sortingsearching;

import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] data = DataGenerator.generate();

        System.out.println("==============================================");
        System.out.println(" TUGAS BESAR: SORTING DAN SEARCHING");
        System.out.println(" Studi Kasus: Antrean Pasien");
        System.out.println(" Atribut: Nomor Antrean (1-10.000)");
        System.out.println("==============================================");
        System.out.println("Jumlah data : " + data.length);
        System.out.println("Seed        : " + DataGenerator.RANDOM_SEED);
        System.out.println("20 data pertama: " +
                Arrays.toString(Arrays.copyOf(data, 20)));

        int min = Arrays.stream(data).min().orElse(0);
        int max = Arrays.stream(data).max().orElse(0);
        System.out.println("Nilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        try {
            BenchmarkRunner.runAll(data);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan file hasil: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
