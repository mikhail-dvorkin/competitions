package codeforces.kotlinheroes15

import kotlin.random.Random

private fun solve() {
	val (n, opCount) = readInts()
	fun perform(ops: List<List<Int>>): LongArray {
		val r = Random(566)
		val v = LongArray(n) { r.nextLong() }
		var h = 0L
		for (i in v.indices) {
			h += (i + 1) * v[i]
		}
		val hs = LongArray(opCount + 1)
		hs[0] = h
		for (i in ops.indices) {
			val (x, y) = ops[i]
			h -= (x + 1) * v[x]
			h -= (y + 1) * v[y]
			val t = v[x]; v[x] = v[y]; v[y] = t
			h += (x + 1) * v[x]
			h += (y + 1) * v[y]
			hs[i + 1] = h
		}
		return hs
	}
	val ops = List(opCount) { readInts().map { it - 1 } }
	val h1 = perform(ops)
	val h2 = perform(ops.reversed())
	var ans = 0
	for (i in ops.indices) {
		if (h1[i] == h2[opCount - 1 - i]) ans++
	}
	println(ans)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
