package org.example;

public class PiEstimator {

    private long hits = 0;
    private long attempts = 0;
    private int workerCount;

    public PiEstimator(int workers) {
        this.workerCount = workers;
    }

    public double estimatePi() {
        if (attempts == 0) return 0.0;
        return 4.0 * (double) hits / attempts;
    }

    public int getWorkers() {
        return workerCount;
    }

    public long getAttempts() {
        return attempts;
    }

    public void setWorkers(int workers) {
        this.workerCount = workers;
    }

    public void launch() throws InterruptedException {
        PiWorker[] pool = new PiWorker[workerCount];
        final int perThread = 1_000_000_000 / workerCount;

        for (int i = 0; i < workerCount; i++) {
            pool[i] = new PiWorker(perThread, i);
            pool[i].start();
        }

        for (PiWorker w : pool) {
            w.join();
        }


        long insideSum = 0;
        long totalSum = 0;

        for (PiWorker w : pool) {
            insideSum += w.getHitCount();
            totalSum += w.getAttemptCount();
        }

        this.hits = insideSum;
        this.attempts = totalSum;

        System.out.println("pi = " + estimatePi());
    }
}
