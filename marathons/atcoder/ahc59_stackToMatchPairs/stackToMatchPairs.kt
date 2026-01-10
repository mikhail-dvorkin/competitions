package marathons.atcoder.ahc59_stackToMatchPairs //TESTING

import java.io.BufferedReader
import java.io.File
import java.io.PrintWriter
import kotlin.math.abs

private const val IS_INTERACTIVE = false
private val TO_EVAL = (0 until 10)
private val EVALUATOR: (() -> Unit)
		= { marathons.utils.evaluate(marathons.utils.atcoder.atcoderVisualizer(::solveIO, IS_INTERACTIVE), TO_EVAL) } //TESTING
//		?= null //SUBMISSION
@Suppress("SENSELESS_COMPARISON")
private val SUBMIT = EVALUATOR == null
private val VERBOSE = !SUBMIT
private var log: PrintWriter? = null
@Suppress("ComplexRedundantLet")
private val TIME_LIMIT = (2_000 - 150)
	.let { it * marathons.utils.Evaluator.localTimeCoefficient((::solve).javaClass) } // TESTING
private var timeStart = 0L
private fun timePassed() = (System.currentTimeMillis() - timeStart) * 1.0 / TIME_LIMIT
private fun checkTimeLimit(threshold: Double = 1.0) { if (timePassed() >= threshold) throw TimeOutException() }
private class TimeOutException : RuntimeException()

val n = 20

fun solveGreedy(field: IntArray, c: Int): String {
	val researchWidth = 64
	val researchDepth = 16
	val magicCarry = 3

	val pos = List(field.size / 2) { mutableListOf<Int>() }
	for (c in field.indices) if (field[c] >= 0) pos[field[c]].add(c)
	fun pair(c: Int) = pos[field[c]].first { it != c }
	val candidatesBottom = rhombus(c, researchWidth, field)
	if (candidatesBottom.isEmpty()) {
		require(field.max() == -1)
		return ""
	}

	var bestEfficiency = Double.MAX_VALUE
	var bestStack = listOf<Int>()
	fun search(stack: List<Int>, stackScore: Int): Pair<List<Int>, Int> {
		val efficiency = stackScore.toDouble() / stack.size
		if (efficiency < bestEfficiency) {
			bestEfficiency = efficiency
			bestStack = stack
		}
		if (stack.size == researchDepth) return stack to stackScore
		val z = stack.last()
		require(z != -1)
		val z2 = pair(z)
		val candidatesNext = rhombus(z, researchWidth, field)
		var vBest = -1
		var scoreBest = Int.MAX_VALUE
		vLoop@for (v in candidatesNext) {
			require(field[v] != -1)
			require(field[pair(v)] != -1)
			for (u in stack) if (field[u] == field[v]) continue@vLoop
			val v2 = pair(v)
			val score = stackScore - dist(z, z2) + dist(z, v) + dist(v, v2) + dist(v2, z2)
			if (score < scoreBest) {
				scoreBest = score
				vBest = v
			}
		}
		if (vBest == -1) return stack to stackScore
		return search(stack + vBest, scoreBest)
	}

	val searchResult = candidatesBottom.map { v ->
		val v2 = pair(v)
		search(listOf(v), dist(c, v) + dist(v, v2))
	}.minBy { it.second }

	fun pathOf(stack: List<Int>): String {
		if (stack.size == 1) return "Z" + path(stack[0], pair(stack[0])) + "Z"
		return "Z" + path(stack[0], stack[1]) + pathOf(stack.drop(1)) + path(pair(stack[1]), pair(stack[0])) + "Z"
	}
	log { searchResult to bestStack to bestEfficiency }
	val stack = bestStack//searchResult.first
	val end = pair(stack[0])

	var carry = -1
	var scoreBest = 0
	vLoop@for (v in candidatesBottom) {
		for (u in stack) if (field[u] == field[v]) continue@vLoop
		val v2 = pair(v)
		val score = magicCarry * (dist(c, stack[0]) - dist(c, v) - dist(v, stack[0])) + dist(v, v2) - dist(end, v2)
		if (score > scoreBest) {
			scoreBest = score
			carry = v
		}
	}

	val path = if (carry == -1) {
		path(c, stack[0]) + pathOf(stack)
	} else {
		path(c, carry) + "Z" + path(carry, stack[0]) + pathOf(stack) + "X"
	}
	log { path to stack.map { field[it] } }

	for (v in stack) {
		val v2 = pair(v)
		field[v] = -1
		field[v2] = -1
	}
	if (carry != -1) {
		field[end] = field[carry]
		field[carry] = -1
	}
	return path + solveGreedy(field, end)
}


fun rhombus(c: Int, amount: Int, field: IntArray): List<Int> {
	val (cy, cx) = decode(c)
	val result = mutableListOf<Int>()
	for (r in 0..2 * n) {
		var x = Math.max(cx - r, 0)
		val xxLast: Int = Math.min(cx + r, n - 1)
		while (x <= xxLast) {
			var u = -1
			while (u <= 1) {
				val y: Int = cy + u * (r - Math.abs(x - cx))
				if (y == cy && u == 1 || y < 0 || y >= n) {
					u += 2
					continue
				}
				if (field[y with x] >= 0) {
					result.add(y with x)
					if (result.size == amount) return result
				}
				u += 2
			}
			x++
		}
	}
	return result
}

val DY = intArrayOf(0, 1, 0, -1)
val DX = intArrayOf(1, 0, -1, 0)
const val DIR = "RDLU"
infix fun Int.with(that: Int) = this * n + that
fun decode(code: Int) = code / n to code % n
fun dist(c1: Int, c2: Int): Int {
	val (y1, x1) = decode(c1)
	val (y2, x2) = decode(c2)
	return abs(y1 - y2) + abs(x1 - x2)
}
fun dirTo(y1: Int, x1: Int, y2: Int, x2: Int): Int {
	if (Math.abs(x1 - x2) < Math.abs(y1 - y2)) {
		return if (y1 < y2) 1 else 3
	}
	return if (x1 < x2) 0 else 2
}
fun path(c1: Int, c2: Int): String {
	var (y, x) = decode(c1)
	val (y2, x2) = decode(c2)
	val sb = StringBuilder()
	while (y != y2 || x != x2) {
		val d = dirTo(y, x, y2, x2)
		sb.append(DIR[d])
		y += DY[d]
		x += DX[d]
	}
	return sb.toString()
}

private fun solve(field: List<List<Int>>, toVisualize: MutableList<Any>?): String {
	if (VERBOSE) log = PrintWriter(File("current~.log").writer(), true)
	timeStart = System.currentTimeMillis()
	val f = field.flatten().toIntArray()
	val ans = solveGreedy(f, 0)
	log?.close()
	return ans
}

private fun solveIO(`in`: BufferedReader, out: PrintWriter): List<Any>? {
	val toVisualize = if (SUBMIT) null else mutableListOf<Any>()
	val n = `in`.readInt()
	val field = List(n) { `in`.readInts() }
	out.println(solve(field, toVisualize).toList().joinToString("\n"))
	out.close()
	return toVisualize
}

fun BufferedReader.readln() = readLine()!!
fun BufferedReader.readStrings() = readln().split(" ")
fun BufferedReader.readInt() = readln().toInt()
fun BufferedReader.readInts() = readStrings().map { it.toInt() }

private inline fun log(msg: () -> Any?) { log?.println(msg()) }
private inline fun info(msg: () -> Any?) { if (VERBOSE) msg().also { print("$it\t"); log { it } } }
private fun oppa() = info { "OPPA" + Thread.currentThread().stackTrace[2].lineNumber }

fun main() {
	@Suppress("USELESS_ELVIS", "UNNECESSARY_SAFE_CALL")
	EVALUATOR?.invoke()
		?: solveIO(System.`in`.bufferedReader(), PrintWriter(System.out, IS_INTERACTIVE))
}
