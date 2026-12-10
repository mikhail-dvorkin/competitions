package codeforces.kotlinheroes15.practice

private fun solve() {
	var xMax = 0
	var yMax = 0
	repeat(readInt()) {
		val (type, a, b) = readStrings()
		val (x, y) = listOf(a, b).map { it.toInt() }.sorted()
		if (type == "+") {
			xMax = maxOf(xMax, x)
			yMax = maxOf(yMax, y)
		} else {
			println((x >= xMax && y >= yMax).iif("YES", "NO"))
		}
	}
}

private fun <T> Boolean.iif(onTrue: T, onFalse: T) = if (this) onTrue else onFalse

fun main() = repeat(1) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
