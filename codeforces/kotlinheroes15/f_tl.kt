package codeforces.kotlinheroes15

import kotlin.math.abs

private fun solve() {
	val (n, colorsCount) = readInts()
	val colors = readInts().map { it - 1 }
	val penalties = readInts()
	data class State(val right: Int, val left: Int, val pos: Boolean)
	fun State.x() = if (pos) right - 1 else -left
	fun color(x: Int) = if (x >= 0) colors[x] else colors[n + x]
	val state0 = State(1, 0, true)
	val map = mutableMapOf<State, MutableList<Pair<Int, Long>>>()
	map[state0] = mutableListOf(0 to 0L)
	var ans = Long.MAX_VALUE
	for (length in 1..n) {
		val seenCount = IntArray(colorsCount)
		var seenSize = 0
		for (right in length downTo 1) {
			val left = length - right
			if (right == length) {
				for (i in -left..<right) {
					if (seenCount[color(i)] == 0) seenSize++
					seenCount[color(i)]++
				}
			} else {
				seenCount[color(right)]--
				if (seenCount[color(right)] == 0) seenSize--
				if (seenCount[color(-left)] == 0) seenSize++
				seenCount[color(-left)]++
			}
			for (pos in listOf(false, true)) {
				val state = State(right, left, pos)
				if (map[state] == null) continue
//				val seen = mutableSetOf<Int>()
//				for (x in -left..<right) seen.add(color(x))
//				for (c in seenCount.indices) require((seenCount[c] > 0) == (c in seen))
				if (seenSize == colorsCount) {
					ans = minOf(ans, map[state]!!.minOf { it.second })
					continue
				}
				val allPairs = map[state]!!.sortedBy { it.first }
				var prevPenalty = Long.MAX_VALUE
				val goodPairs = mutableListOf<Pair<Int, Long>>()
				for ((time, penalty) in allPairs) {
					if (penalty >= prevPenalty) continue
					prevPenalty = penalty
					goodPairs.add(time to penalty)
				}

				val x = state.x()
				for (pos2 in listOf(false, true)) {
					val newState = State(right + if (pos2) 1 else 0, left + if(pos2) 0 else 1, pos2)
					val newX = newState.x()
					val newColor = color(newX)
					val penaltyCoef = if (seenCount[newColor] > 0) 0 else penalties[newColor]
					for ((time, penalty) in goodPairs) {
						val newTime = time + abs(x - newX)
						val newPenalty = penalty + penaltyCoef * newTime
						if (newState !in map) map[newState] = mutableListOf()
						map[newState]!!.add(newTime to newPenalty)
					}
				}
			}
		}
	}
	println(ans)
}

private fun solveSlow() {
	val (n, colorsCount) = readInts()
	val colors = readInts().map { it - 1 }
	val penalties = readInts()
	data class State(val right: Int, val left: Int, val pos: Boolean)
	fun State.x() = if (pos) right - 1 else -left
	fun color(x: Int) = if (x >= 0) colors[x] else colors[n + x]
	val state0 = State(1, 0, true)
	val map = mutableMapOf<State, MutableList<Pair<Int, Long>>>()
	map[state0] = mutableListOf(0 to 0L)
	var ans = Long.MAX_VALUE
	for (length in 1..n) {
		for (right in 1..length) {
			val left = length - right
			for (pos in listOf(false, true)) {
				val state = State(right, left, pos)
				if (map[state] == null) continue
				val seen = mutableSetOf<Int>()
				for (x in -left..right - 1) {
					seen.add(color(x))
				}
				if (seen.size == colorsCount) {
					ans = minOf(ans, map[state]!!.minOf { it.second })
					continue
				}
				val x = state.x()
				for (pos2 in listOf(false, true)) {
					val newState = State(right + if (pos2) 1 else 0, left + if(pos2) 0 else 1, pos2)
					val newX = newState.x()
					val newColor = color(newX)
					val penaltyCoef = if (newColor in seen) 0 else penalties[newColor]
					for ((time, penalty) in map[state]!!) {
						val newTime = time + abs(x - newX)
						val newPenalty = penalty + penaltyCoef * newTime
						if (newState !in map) map[newState] = mutableListOf()
						map[newState]!!.add(newTime to newPenalty)
					}
				}
			}
		}
	}
	println(ans)
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
