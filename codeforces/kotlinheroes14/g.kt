package codeforces.kotlinheroes14

import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sqrt

private fun solve(wid: Int, hei: Int, r: Int): Int {
	require(wid >= hei)
	var ans = 0
	for (y in 0..hei) {
		var low = legUp(r, y)
		var high = wid - legUp(r, hei - y)
		when ((y <= r) to (y >= hei - r)) {
			false to false -> continue
			true to false -> high = r
			false to true -> low = wid - r
		}
		if (low <= high) ans += high - low + 1
	}
	return ans
}

private fun legUp(h: Int, a: Int) = if (a > h) 0 else sqrtCeilUp(h.sqr() - a.sqr())

private fun sqrtCeilUp(x: Long): Int {
	val y = floor(sqrt(x.toDouble())).roundToInt()
	return y + if (y.toLong() * y <= x) 1 else 0
}

private fun Int.sqr() = this.toLong() * this

private fun solve() {
	val (wid, hei, r) = readInts()
	println(if (wid < hei) solve(hei, wid, r) else solve(wid, hei, r))
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
