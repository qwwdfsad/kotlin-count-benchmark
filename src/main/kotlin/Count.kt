package org.qwwdfsad

// Stdlib copy-paste
public inline fun <T> Iterable<T>.countBaseline(predicate: (T) -> Boolean): Int {
    if (this is Collection && isEmpty()) return 0
    var count = 0
    for (element in this) {
        if (predicate(element)) ++count
        checkCountOverflow(count)
    }
    return count
}

public inline fun <T> Iterable<T>.countOpto(predicate: (T) -> Boolean): Int {
    if (this is Collection && isEmpty()) return 0
    var count = 0
    for (element in this) {
        // NB: the only diff in line
        count += if (predicate(element)) 1 else 0
        checkCountOverflow(count)
    }
    return count
}

inline fun checkCountOverflow(count: Int): Int {
    if (count < 0) {
        error("")
    }
    return count
}


// The same
public inline fun IntArray.countBaseline(predicate: (Int) -> Boolean): Int {
    var count = 0
    for (element in this) {
        if (predicate(element)) ++count
    }
    return count
}

public inline fun IntArray.countOpto(predicate: (Int) -> Boolean): Int {
    var count = 0
    for (element in this) {
        count += if (predicate(element)) 1 else 0
    }
    return count
}

