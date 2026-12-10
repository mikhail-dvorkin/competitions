package codeforces.kotlinheroes15.practice

private fun solve() {
	val s = readln()
	val sorted = s.toList().sorted()
	val good = sorted.indices.all { sorted[it] == sorted[0] + it }
	println(good.iif("Yes", "No"))
}

private fun <T> Boolean.iif(onTrue: T, onFalse: T) = if (this) onTrue else onFalse

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
