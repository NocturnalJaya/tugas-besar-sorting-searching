package id.jaya.sortingsearching;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class BenchmarkRunner {
    private static final int[] SIZES = {100, 1_000, 5_000, 10_000};
    private static final int REPETITIONS = 5;

    private BenchmarkRunner() {}

    public static void runAll(int[] originalData) throws IOException {
        List<ExperimentResult> sortingResults = runSortingExperiments(originalData);
        List<ExperimentResult> searchingResults = runSearchingExperiments(originalData);

        printResults("HASIL EKSPERIMEN SORTING", sortingResults);
        printResults("HASIL EKSPERIMEN SEARCHING", searchingResults);

        Path resultsDirectory = Path.of("results");
        Files.createDirectories(resultsDirectory);
        writeCsv(resultsDirectory.resolve("sorting_results.csv"), sortingResults, false);
        writeCsv(resultsDirectory.resolve("searching_results.csv"), searchingResults, true);

        System.out.println("\nFile CSV tersimpan di folder: " + resultsDirectory.toAbsolutePath());
    }

    private static List<ExperimentResult> runSortingExperiments(int[] originalData) {
        List<ExperimentResult> results = new ArrayList<>();

        for (int size : SIZES) {
            int[] prefix = Arrays.copyOf(originalData, size);

            for (String condition : new String[]{"Random", "Ascending", "Descending"}) {
                int[] prepared = prefix.clone();

                if (condition.equals("Ascending")) {
                    Arrays.sort(prepared);
                } else if (condition.equals("Descending")) {
                    Arrays.sort(prepared);
                    reverse(prepared);
                }

                results.add(measureSort("Bubble Sort", prepared, condition,
                        SortingAlgorithms::bubbleSort));
                results.add(measureSort("Insertion Sort", prepared, condition,
                        SortingAlgorithms::insertionSort));
            }
        }
        return results;
    }

    private static ExperimentResult measureSort(String name, int[] source, String condition,
                                                  SortFunction function) {
        long totalTime = 0;
        long totalComparisons = 0;

        for (int run = 0; run < REPETITIONS; run++) {
            int[] workingCopy = source.clone(); // salinan dibuat di luar waktu pengukuran
            long start = System.nanoTime();
            long comparisons = function.sort(workingCopy);
            long end = System.nanoTime();

            if (!isAscending(workingCopy)) {
                throw new IllegalStateException(name + " menghasilkan urutan yang salah.");
            }

            totalTime += (end - start);
            totalComparisons += comparisons;
        }

        return new ExperimentResult(name, source.length, condition,
                (double) totalTime / REPETITIONS,
                (double) totalComparisons / REPETITIONS, -1);
    }

    private static List<ExperimentResult> runSearchingExperiments(int[] originalData) {
        List<ExperimentResult> results = new ArrayList<>();

        for (int size : SIZES) {
            int[] sorted = Arrays.copyOf(originalData, size);
            Arrays.sort(sorted);

            int[] targets = {
                    sorted[0],
                    sorted[size / 2],
                    sorted[size - 1],
                    DataGenerator.MAX_VALUE + 1
            };
            String[] positions = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};

            for (int i = 0; i < targets.length; i++) {
                int target = targets[i];
                String position = positions[i];

                results.add(measureSearch("Linear Search", sorted, target, position,
                        SearchingAlgorithms::linearSearch));
                results.add(measureSearch("Interpolation Search", sorted, target, position,
                        SearchingAlgorithms::interpolationSearch));
            }
        }
        return results;
    }

    private static ExperimentResult measureSearch(String name, int[] sorted, int target,
                                                   String position, SearchFunction function) {
        long totalTime = 0;
        long totalComparisons = 0;
        int foundIndex = -1;

        for (int run = 0; run < REPETITIONS; run++) {
            long start = System.nanoTime();
            SearchingAlgorithms.SearchResult result = function.search(sorted, target);
            long end = System.nanoTime();

            totalTime += (end - start);
            totalComparisons += result.getComparisons();
            foundIndex = result.getIndex();
        }

        return new ExperimentResult(name, sorted.length, position,
                (double) totalTime / REPETITIONS,
                (double) totalComparisons / REPETITIONS, foundIndex);
    }

    private static void reverse(int[] data) {
        for (int left = 0, right = data.length - 1; left < right; left++, right--) {
            int temp = data[left];
            data[left] = data[right];
            data[right] = temp;
        }
    }

    private static boolean isAscending(int[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1] > data[i]) return false;
        }
        return true;
    }

    private static void printResults(String title, List<ExperimentResult> results) {
        System.out.println("\n" + title);
        System.out.printf("%-23s | %6s | %-16s | %18s | %16s | %10s%n",
                "Algoritma", "Ukuran", "Skenario", "Rata-rata waktu (ns)",
                "Rata-rata perbandingan", "Indeks");
        System.out.println("-".repeat(112));

        for (ExperimentResult result : results) {
            System.out.printf("%-23s | %6d | %-16s | %18.2f | %22.2f | %10d%n",
                    result.getAlgorithm(), result.getSize(), result.getScenario(),
                    result.getAverageTimeNs(), result.getAverageComparisons(),
                    result.getFoundIndex());
        }
    }

    private static void writeCsv(Path path, List<ExperimentResult> results,
                                 boolean includeIndex) throws IOException {
        StringBuilder csv = new StringBuilder();
        csv.append("Algoritma,Ukuran,Skenario,Rata-rata waktu (ns),Rata-rata perbandingan");
        if (includeIndex) csv.append(",Indeks ditemukan");
        csv.append("\n");

        for (ExperimentResult result : results) {
            csv.append(csvEscape(result.getAlgorithm())).append(',')
                    .append(result.getSize()).append(',')
                    .append(csvEscape(result.getScenario())).append(',')
                    .append(String.format(java.util.Locale.US, "%.2f", result.getAverageTimeNs())).append(',')
                    .append(String.format(java.util.Locale.US, "%.2f", result.getAverageComparisons()));
            if (includeIndex) csv.append(',').append(result.getFoundIndex());
            csv.append('\n');
        }
        Files.writeString(path, csv.toString());
    }

    private static String csvEscape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    @FunctionalInterface
    private interface SortFunction {
        long sort(int[] data);
    }

    @FunctionalInterface
    private interface SearchFunction {
        SearchingAlgorithms.SearchResult search(int[] data, int target);
    }
}
