package codeforces.kotlinheroes14.practice

private fun solve() {
	val n = readInts()[0]
	val (notAsked, knows) = List(2) { readInts().map { it - 1 } }
	val doesNotKnow = (0 until n) - knows.toSet()
	for (x in notAsked) {
		print((setOf(x).containsAll(doesNotKnow)).toInt())
	}
	println()
}

private fun Boolean.toInt() = if (this) 1 else 0

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
