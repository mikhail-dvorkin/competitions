package codeforces.kotlinheroes15

import kotlin.random.Random

private fun solve() {
	val (n, swapCount) = readInts()
	val swaps = List(swapCount) { readInts().map { it - 1 } }
	val h1 = perform(n, swaps).dropLast(1)
	val h2 = perform(n, swaps.reversed()).dropLast(1).reversed()
	val ans = h1.indices.count { h1[it] == h2[it] }
	println(ans)
}

fun perform(n: Int, swaps: List<List<Int>>): List<Long> {
	val r = Random(566)
	val a = LongArray(n) { r.nextLong() }
	return swaps.scan(0L) { hash, (x, y) ->
		a.swap(x, y)
		hash + (x - y) * (a[x] - a[y])
	}
}

private fun LongArray.swap(x: Int, y: Int) { val t = this[x]; this[x] = this[y]; this[y] = t }

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
