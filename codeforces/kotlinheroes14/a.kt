package codeforces.kotlinheroes14

import kotlin.math.sign

private fun solve(): Boolean {
	val k = readInt()
	val (a1, b1) = readInts()
	val (a2, b2) = readInts()
	return when ((b1 + b2 + k - a1 - a2).sign) {
		1 -> true
		0 -> a1 <= b1 || a2 <= b2
		else -> false
	}
}

fun main() = repeat(readInt()) { println(solve().iif("YES", "NO")) }

private fun <T> Boolean.iif(onTrue: T, onFalse: T) = if (this) onTrue else onFalse

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
