class NanoTimeTemplate {

    static void exampleFunction() {
        int sum = 0;
        for (int i = 0; i < 1_000_000; i++) {
            sum += i;
        }
    }

    public static void main(String[] args) {
        // Warm-up (optional, so JIT optimizes the code first)
        for (int i = 0; i < 5; i++) {
            exampleFunction();
        }

        // Repeat measurement multiple times
        int runs = 10;
        long totalTime = 0;

        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            exampleFunction();
            long end = System.nanoTime();
            long duration = end - start;
            totalTime += duration;
            System.out.println("Run " + (i+1) + ": " + duration / 1_000_000.0 + " ms");
        }

        double avgTime = totalTime / (runs * 1_000_000.0);
        System.out.println("\nAverage Time: " + avgTime + " ms");
    }
}
