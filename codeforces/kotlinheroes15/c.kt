package codeforces.kotlinheroes15

private fun solve() {
	val (hei, _) = readInts()
	val (a, b) = List(2) { readInts() }
	val color = (1..<a.size).cumulativeCount { i -> a[i] != a[i - 1] && b[i - 1] + b[i] <= hei }
	repeat(readInt()) {
		val (l, r) = readInts().map { it - 1 }
		println(color[r] - color[l] + 1)
	}
}

private fun <T> Iterable<T>.cumulativeCount(predicate: (T) -> Boolean) = scan(0) { acc, t -> acc + if (predicate(t)) 1 else 0 }

fun main() = repeat(1) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
