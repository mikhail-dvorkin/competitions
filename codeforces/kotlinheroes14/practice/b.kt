package codeforces.kotlinheroes14.practice

private fun solve() {
	val (a, b, d, e) = readInts()
	val candidates = setOf(a + b, d - b, e - d)
	val ans = candidates.maxOf { c ->
		listOf(a + b == c, b + c == d, c + d == e).count { it }
	}
	println(ans)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
