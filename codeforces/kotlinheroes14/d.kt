package codeforces.kotlinheroes14

private fun solve(): Boolean {
	readInts()
	val a = readInts()
	val b = readInts()
	return can(a) intersects can(b)
}

private fun can(a: List<Int>) = a.letIf(a.size > 1) { a.subList(1, a.size - 1) }.toSet()

fun main() = repeat(readInt()) { println(solve().iif("YES", "NO")) }

private inline fun <T> T.letIf(condition: Boolean, block: (T) -> T) = if (condition) block(this) else this
private fun <T> Boolean.iif(onTrue: T, onFalse: T) = if (this) onTrue else onFalse
private infix fun <T> Set<T>.intersects(that: Set<T>) = if (size < that.size) any { it in that } else that.any { it in this }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
