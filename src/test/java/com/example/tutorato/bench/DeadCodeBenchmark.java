package com.example.tutorato.bench;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.concurrent.TimeUnit;

/** La trappola della dead code elimination (vedi slide JMH del corso). */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(1)
@State(Scope.Thread)
public class DeadCodeBenchmark {

    int n = 1_000;                      // nello State: evita anche il constant folding

    private long somma() {              // lavoro "vero": somma dei quadrati 0..n-1
        long s = 0;
        for (int i = 0; i < n; i++) {
            s += (long) i * i;
        }
        return s;
    }

    @Benchmark
    public void vuoto() {               // riferimento: un metodo che non fa nulla
    }

    @Benchmark
    public void sbagliato() {
        somma();                        // risultato ignorato: la JVM puo' eliminarlo
    }

    @Benchmark
    public long giustoReturn() {
        return somma();                 // il risultato esce dal metodo
    }

    @Benchmark
    public void giustoBlackhole(Blackhole bh) {
        bh.consume(somma());            // oppure lo "consumo" in un Blackhole
    }

    public static void main(String[] args) throws RunnerException {
        new Runner(new OptionsBuilder()
                .include(DeadCodeBenchmark.class.getSimpleName())
                .build()).run();
    }
}
