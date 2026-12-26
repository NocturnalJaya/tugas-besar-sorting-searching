package id.jaya.sortingsearching;

public class ExperimentResult {
    private final String algorithm;
    private final int size;
    private final String scenario;
    private final double averageTimeNs;
    private final double averageComparisons;
    private final int foundIndex;

    public ExperimentResult(String algorithm, int size, String scenario,
                            double averageTimeNs, double averageComparisons, int foundIndex) {
        this.algorithm = algorithm;
        this.size = size;
        this.scenario = scenario;
        this.averageTimeNs = averageTimeNs;
        this.averageComparisons = averageComparisons;
        this.foundIndex = foundIndex;
    }

    public String getAlgorithm() { return algorithm; }
    public int getSize() { return size; }
    public String getScenario() { return scenario; }
    public double getAverageTimeNs() { return averageTimeNs; }
    public double getAverageComparisons() { return averageComparisons; }
    public int getFoundIndex() { return foundIndex; }
}
