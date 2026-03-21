package codeforces.kotlinheroes14

import kotlin.math.abs
import kotlin.math.sign

private fun solve() {
	readInts()
	val a = readInts()
	val xs = readLongs().map { it - 1 }
	val pos = a.zipWithNext { x, y -> abs(x - y).let { if (it == 0) 2 else it } }.scan(0L, Long::plus)
	fun query(x: Long): Int {
		if (x > pos.last()) return -1
		val i = (-1..pos.size).binarySearch { pos[it] >= x }
		if (x == pos[i]) return a[i]
		if (x == pos[i - 1] + 1 && a[i - 1] == a[i]) return 0
		return a[i - 1] + (x - pos[i - 1]).toInt() * (a[i] - a[i - 1]).sign
	}
	println(xs.map(::query).joinToString(" "))
}

fun main() = repeat(1) { solve() }

private fun IntRange.binarySearch(predicate: (Int) -> Boolean): Int {
	var (low, high) = this.first to this.last // must be false ... must be true
	while (low + 1 < high) (low + (high - low) / 2).also { if (predicate(it)) high = it else low = it }
	return high // first true
}

private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
private fun readLongs() = readStrings().map { it.toLong() }
