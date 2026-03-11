package org.qwwdfsad

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Fork
import org.openjdk.jmh.annotations.Measurement
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.annotations.Warmup
import java.util.concurrent.TimeUnit
import kotlin.random.Random

@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Benchmark)
@Fork(1)//, jvm = "/Users/qwwdfsad/workspace/jdk/build/macosx-aarch64-server-fastdebug/images/jdk-bundle/jdk-27.jdk/Contents/Home/bin/java")
//@Fork(1, jvm = "/Users/qwwdfsad/Desktop/okhttp-kotlinc-bench/graalvm-jdk-25+37.1/Contents/Home/bin/java")
open class CountPredicateBenchmark {

    private val input = List(10_000) { if (Random.nextBoolean()) 37 else Random.nextInt() }

    @Benchmark
//    @Fork(jvm = "/Users/qwwdfsad/workspace/jdk/build/macosx-aarch64-server-fastdebug/images/jdk-bundle/jdk-27.jdk/Contents/Home/bin/java", jvmArgsPrepend = ["-XX:PrintIdealGraphLevel=3", "-XX:PrintIdealGraphFile=baseline.xml"])
//    @Fork(jvm = "/Users/qwwdfsad/Desktop/okhttp-kotlinc-bench/graalvm-jdk-25+37.1/Contents/Home/bin/java")
    fun countBaseline() = input.countBaseline { it == 37 }

    @Benchmark
//    @Fork(jvm = "/Users/qwwdfsad/workspace/jdk/build/macosx-aarch64-server-fastdebug/images/jdk-bundle/jdk-27.jdk/Contents/Home/bin/java", jvmArgsPrepend = ["-XX:PrintIdealGraphLevel=3", "-XX:PrintIdealGraphFile=opto.xml"])
//    @Fork(jvm = "/Users/qwwdfsad/Desktop/okhttp-kotlinc-bench/graalvm-jdk-25+37.1/Contents/Home/bin/java")
    fun countOpto() = input.countOpto { it == 37 }
}
