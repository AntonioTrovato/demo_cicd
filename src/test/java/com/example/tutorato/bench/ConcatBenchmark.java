package com.example.tutorato.bench;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.concurrent.TimeUnit;

/** Micro-benchmark: concatenare stringhe con + oppure con StringBuilder? */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(1)
@State(Scope.Thread)
public class ConcatBenchmark {

    @Param({"10", "100", "1000"})
    int n;

    @Benchmark
    public String concatConPiu() {
        String s = "";
        for (int i = 0; i < n; i++) {
            s += i;
        }
        return s;                       // restituisco il risultato: niente dead code elimination
    }

    @Benchmark
    public String concatConStringBuilder() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(i);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws RunnerException {
        new Runner(new OptionsBuilder()
                .include(ConcatBenchmark.class.getSimpleName())
                .build()).run();
    }
}
