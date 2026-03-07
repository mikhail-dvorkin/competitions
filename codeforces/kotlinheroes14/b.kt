package codeforces.kotlinheroes14

private fun solve() {
	val (a, b, a2, b2) = readInts()
	val common = maxOf(minOf(a2, b2) - maxOf(a, b), 0)
	println(a2 + b2 - a - b - common)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
