package codeforces.kotlinheroes14

import kotlin.math.abs

private fun solve() {
	readInts()
	val a = readInts()
	val xs = readLongs().map { it - 1 }
	val pos = LongArray(a.size)
	val trash = mutableSetOf<Long>()
	for (i in 1 until a.size) {
		if (a[i] == a[i - 1]) {
			pos[i] = pos[i - 1] + 2
			trash.add(pos[i] - 1)
			continue
		}
		pos[i] = pos[i - 1] + abs(a[i] - a[i - 1])
	}
	for (x in xs) {
		if (trash.contains(x)) {
			print("0 ")
			continue
		}
		if (x > pos.last()) {
			print("-1 ")
			continue
		}
		val i = (-1..pos.size).binarySearch { pos[it] >= x }
		if (x == pos[i]) {
			print("${a[i]} ")
			continue
		}
		val y = a[i - 1] + (x - pos[i - 1]) * (a[i] - a[i - 1]).compareTo(0)
		print("$y ")
	}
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
