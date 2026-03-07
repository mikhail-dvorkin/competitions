package codeforces.kotlinheroes14

private fun solve(): Boolean {
	val k = readInt()
	val (a1, b1) = readInts()
	val (a2, b2) = readInts()
	if (b1 + b2 + k > a1 + a2) return true
	if (b1 + b2 + k == a1 + a2) {
		return !((a1 > b1) && (a2 > b2))
	}
	return false
}

fun main() = repeat(readInt()) { println(solve().iif("YES", "NO")) }

private fun <T> Boolean.iif(onTrue: T, onFalse: T) = if (this) onTrue else onFalse

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
