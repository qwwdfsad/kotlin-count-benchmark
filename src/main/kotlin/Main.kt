package org.qwwdfsad

import org.openjdk.jmh.annotations.*
import java.util.concurrent.TimeUnit

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(1)
@State(Scope.Benchmark)
open class CountBenchmark {

    @Param("100", "1000", "10000")
    var size: Int = 0

    lateinit var list: List<Int>

    @Setup
    fun setup() {
        list = (1..size).toList()
    }

    @Benchmark
    fun count(): Int {
        return list.count { it % 2 == 0 }
    }
}
