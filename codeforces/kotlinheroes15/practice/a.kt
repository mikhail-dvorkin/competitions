package codeforces.kotlinheroes15.practice

private fun solve() {
	val (h, m) = readInts()
	val t = h * 60 + m
	println(24 * 60 - t)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
