package codeforces.kotlinheroes15.practice

private fun solve() {
	val (n, m, k) = readInts()
	val hand = n / k
	val my = minOf(m, hand)
	val theirTotal = m - my
	val theirMax = theirTotal ceilDiv (k - 1)
	println(my - theirMax)
}

private infix fun Int.ceilDiv(other: Int) = (this + other - 1) / other

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
