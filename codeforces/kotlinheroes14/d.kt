package codeforces.kotlinheroes14

private fun solve() {
	readInts()
	val a = readInts()
	val b = readInts()
	println(if (can(a).intersect(can(b)).isNotEmpty()) "YES" else "NO")
}

private fun can(a: List<Int>): Set<Int> {
	if (a.size == 1) return a.toSet()
	return a.drop(1).dropLast(1).toSet()
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
