package codeforces.kotlinheroes14.practice

private fun solve() {
	val (n, k) = readInts()
	val (a, b) = List(2) { readInts().groupBy { it }.mapValues { it.value.size } }
	val xs = (a.keys + b.keys).toSet().sorted()
	var ans = 0L
	var buy = n
	var negative = 0
	for (x in xs) {
		if (negative <= k) ans = maxOf(ans, buy * x.toLong())
		val aHere = a[x] ?: 0
		val bHere = b[x] ?: 0
		buy -= bHere
		negative += aHere - bHere
	}
	println(ans)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
