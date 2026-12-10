package codeforces.kotlinheroes15

private fun solve() {
	val (hei, wid) = readInts()
	val a = readInts()
	val b = readInts()
	val color = IntArray(wid)
	for (i in 1..<wid) {
		val new = (a[i] != a[i - 1] && b[i - 1] + b[i] <= hei)
		color[i] = color[i - 1] + if (new) 1 else 0
	}
	repeat(readInt()) {
		val (l, r) = readInts().map { it - 1 }
		println(color[r] - color[l] + 1)
	}
}

fun main() = repeat(1) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
