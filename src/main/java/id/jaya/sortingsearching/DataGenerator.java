package id.jaya.sortingsearching;

import java.util.Random;

public final class DataGenerator {
    public static final int DATA_COUNT = 10_000;
    public static final int MIN_VALUE = 1;
    public static final int MAX_VALUE = 10_000;
    public static final long RANDOM_SEED = 42L;

    private DataGenerator() {}

    public static int[] generate() {
        Random random = new Random(RANDOM_SEED);
        int[] data = new int[DATA_COUNT];

        for (int i = 0; i < data.length; i++) {
            data[i] = MIN_VALUE + random.nextInt(MAX_VALUE - MIN_VALUE + 1);
        }
        return data;
    }
}
