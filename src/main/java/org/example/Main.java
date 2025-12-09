package org.example;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        long start = System.currentTimeMillis();

        PiEstimator estimator = new PiEstimator(32);
        estimator.launch();

        long end = System.currentTimeMillis();

        System.out.println("Total attempts: " + estimator.getAttempts());
        System.out.println("Threads used:   " + estimator.getWorkers());
        System.out.println("Overall time:   " + (end - start) + " ms");
    }
}
