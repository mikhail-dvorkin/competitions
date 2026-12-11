package codeforces.kotlinheroes15

import kotlin.math.abs

private fun solve() {
	val (n, a, b) = readInts()
	val candidates = listOf(1, n, (a + b) / 2)
	println(candidates.maxOf { minOf(abs(it - a), abs(it - b)) } )
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
