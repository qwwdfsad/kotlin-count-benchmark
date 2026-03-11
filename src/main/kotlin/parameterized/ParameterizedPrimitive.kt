package org.qwwdfsad.parameterized

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Fork
import org.openjdk.jmh.annotations.Measurement
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Param
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.Setup
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.annotations.Warmup
import org.qwwdfsad.countBaseline
import org.qwwdfsad.countOpto
import java.util.concurrent.TimeUnit
import kotlin.random.Random

// The same as the main playground but with params
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Benchmark)
@Fork(1)
open class ParameterizedPrimitive {

    @Param("100", "1000", "10000")
    public var size: Int = -1

    @Param("0", "15", "50", "85", "100")
    public var hits_percentage: Int = -1

    public var input = IntArray(0)

    @Setup
    fun setup() {
        input = IntArray(size) {
            if (it < (size * hits_percentage) / 100) 37
            else 36
        }
        input.shuffle()
    }

    @Benchmark
    fun countBaseline() = input.countBaseline { it == 37 }

    @Benchmark
    fun countOpto() = input.countOpto { it == 37 }
}

// Did I manage to do fourth-grade math correctly while sleep deprived?
fun main() {
    for (size in listOf(100, 1000, 10000)) {
        for (pct in listOf(0, 15, 50, 85, 100)) {
            val b = ParameterizedPrimitive()
            b.size = size
            b.hits_percentage = pct
            b.setup()
            val count = b.countBaseline()
            val actualPct = count.toDouble() / size * 100
            println("size=$size, hits_percentage=$pct -> count=$count, actual=%.1f%%".format(actualPct))
        }
    }
}

