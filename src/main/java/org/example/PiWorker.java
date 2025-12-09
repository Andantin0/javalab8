package org.example;

import java.util.concurrent.ThreadLocalRandom;

public class PiWorker extends Thread {

    private final int cycles;
    private final int id;

    private long hits = 0;
    private long attempts = 0;
    private long durationMs = 0;

    public PiWorker(int cycles, int id) {
        this.cycles = cycles;
        this.id = id;
    }

    private boolean pointInside(double x, double y) {
        return x * x + y * y <= 1.0;
    }

    @Override
    public void run() {
        long started = System.currentTimeMillis();

        ThreadLocalRandom rng = ThreadLocalRandom.current();
        for (int i = 0; i < cycles; i++) {
            double x = rng.nextDouble();
            double y = rng.nextDouble();

            if (pointInside(x, y)) {
                hits++;
            }
            attempts++;
        }

        durationMs = System.currentTimeMillis() - started;
        System.out.println("Worker #" + id + " done in " + durationMs + " ms");
    }

    public long getHitCount() {
        return hits;
    }

    public long getAttemptCount() {
        return attempts;
    }

    public long getDurationMs() {
        return durationMs;
    }
}
