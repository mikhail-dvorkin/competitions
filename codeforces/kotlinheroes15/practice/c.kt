package codeforces.kotlinheroes15.practice

private fun solve() {
	readln()
	val a = readInts().sorted()
	println(minOf(a[a.size - 2] - a[0], a[a.size - 1] - a[1]))
}

fun main() = repeat(1) { solve() }

private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
