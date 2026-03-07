package codeforces.kotlinheroes14

import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * wid > hei
 */
private fun solve(wid: Int, hei: Int, r: Int): Int {
	var ans = 0
	for (y in 0..hei) {
		var low = 0
		var high = wid

		if (y <= r) low = sqrtCeil(r.toLong() * r - y.toLong() * y)
		if (y >= hei - r) high = wid - sqrtCeil(r.toLong() * r - (hei - y).toLong() * (hei - y))
		if (low > high) continue
		if (y <= r && y >= hei - r) {
			ans += high - low + 1
			continue
		}
		if (y <= r) {
			high = r
			if (low > high) continue
			ans += high - low + 1
			continue
		}
		if (y >= hei - r) {
			low = wid - r
			if (low > high) continue
			ans += high - low + 1
			continue
		}
	}
	return ans
}

fun sqrtCeil(x: Long): Int {
	var y = floor(sqrt(x.toDouble())).roundToInt()
	while (y.toLong() * y <= x) y++
	return y
}

private fun solve() {
	val (wid, hei, r) = readInts()
	println(if (wid < hei) solve(hei, wid, r) else solve(wid, hei, r))
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
