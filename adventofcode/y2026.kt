@file:Suppress("unused")
package adventofcode

import java.io.File
import java.math.BigInteger

val frame = Throwable().stackTrace[0]!!
val year = frame.fileName!!.split(".")[0]
val packageDir = frame.className.substringBeforeLast(".").replace(".", "/")
val methods = Class.forName(frame.className).declaredMethods.associateBy { it.name }

fun data(day: Int) = File("$packageDir/inputs~/$year/$day.txt").readLines()

fun main() {
	val days = methods.keys.filter { it.startsWith("day") }.map { it.removePrefix("day").toInt() }
	for (day in days.sortedDescending()) {
		println("Day $day:")
		val data = data(day)
		val method = methods["day$day"]!!
		val ans = method.invoke(null, data).toString()
		println(ans)
	}
}

fun day1(input: List<String>): List<BigInteger> {
	val take = 3
	val data = input.map { it.toInt() }
	val keyToCount = data.groupBy { it }.map { it.key to it.value.count() }.sortedByDescending { it.second }
	return listOf(keyToCount, keyToCount.reversed()).map { sorted ->
		require(sorted[take - 1].second != sorted[take].second)
		sorted.take(take).map { it.first.toBigInteger() }.reduce(BigInteger::multiply)
	}
}

fun solve2(level: Int, input: String, letters: String = "roygbv"): Int {
	val n = letters.length
	val data = input.map { letters.indexOf(it) }
	if (level == 1) {
		return data.fold(0) { position, c -> position + (c - position % n + n - 1) % n + 1 }
	}
	val count = IntArray(n)
	for (c in data) count[c]++
	var position = 0
	while (count.sum() > 0) {
		var c = position % n
		while (count[c] == 0) c = (c + n - 1) % n
		position += (c - position % n + n - 1) % n + 1
		count[c]--
	}
	return position
}

fun day2(input: List<String>): List<Int> {
	require(solve2(1, "roygbv") == 11)
	require(solve2(1, "vbgyor") == 30)
	require(solve2(1, "vvvvvv") == 35)
	require(solve2(2, "vrvbvg") == 33)
	require(solve2(2, "groovyyoyo") == 55)
	require(solve2(2, "roygbvroygbvroygbv") == 103)
	val data = input[0]
	return (1..2).map { solve2(it, data) }
}

/**
 * As solved online:
 * https://www.youtube.com/live/JBHUL0N5zRY
 */
fun day3(input: List<String>): Pair<Int, Int> {
	val hei = input.size
	val wid = input[0].length
	var ans1 = 0
	// left-top corner
	for (y in 0 until hei) for (x in 0 until wid) {
		if (input[y][x] != '#') continue
		for (s in 1..maxOf(hei, wid)) {
			// right-bottom corner
			val y2 = y + s
			val x2 = x + s
			if (y2 >= hei || x2 >= wid) break
			if (input[y2][x2] != '#' || input[y][x2] != '#' || input[y2][x] != '#') {
				continue
			}
			ans1++
		}
	}
	var ans2 = 0
	// v1
	for (y1 in 0 until hei) for (x1 in 0 until wid) {
		if (input[y1][x1] != '#') continue
		// v2
		for (y2 in 0 until hei) for (x2 in 0 until wid) {
			if (input[y2][x2] != '#') continue
			if (y2 == y1 && x2 == x1) continue
			val dy = y2 - y1
			val dx = x2 - x1
			/*
			1
			       2

		 4
			     3
			 */
			val y3 = y2 + dx
			val x3 = x2 - dy
			val y4 = y3 - dy
			val x4 = x3 - dx
			if (y3 !in 0..<hei || x3 !in 0..<wid ||
				input[y3][x3] != '#') continue
			if (y4 !in 0..<hei || x4 !in 0..<wid ||
				input[y4][x4] != '#') continue
			ans2++
		}
	}
	ans2 /= 4
	return ans1 to ans2
}

fun solve4(data: String): Int {
	return (1..data.length).first { period ->
		val letters = CharArray(period) { '?' }
		for (i in data.indices) {
			if (data[i] == '?') continue
			val j = i % period
			if (letters[j] == '?') letters[j] = data[i]
			if (letters[j] != data[i]) return@first false
		}
		true
	}
}

fun day4(input: List<String>): Pair<Int, Int> {
	require(solve4("rgbrgbrgbr") == 3)
	require(solve4("?rv") == 2)
	require(solve4("o??v???y") == 5)
	require(solve4("??bg?v??") == 4)
	require(solve4("??b?????") == 1)
	require(solve4("???") == 1)
	require(solve4("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r") == 16)
	return input.sumOf(::solve4) to solve4(input.joinToString(""))
}
