package codeforces.kotlinheroes14.practice

private fun solve() {
	readInt()
	val a = readInts()
	val ans = a.groupBy { it }.values.sumOf { it.size / 2 }
	println(ans)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
