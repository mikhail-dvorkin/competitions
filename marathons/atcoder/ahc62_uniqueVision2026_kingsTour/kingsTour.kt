package marathons.atcoder.ahc62_uniqueVision2026_kingsTour

import java.io.BufferedReader
import java.io.File
import java.io.PrintWriter
import kotlin.math.abs
import kotlin.math.max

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
private val TIME_LIMIT = (3_000 - 150)
	.let { it * marathons.utils.Evaluator.localTimeCoefficient((::solve).javaClass) } // TESTING
private var timeStart = 0L
private fun timePassed() = (System.currentTimeMillis() - timeStart) * 1.0 / TIME_LIMIT
private fun checkTimeLimit(threshold: Double = 1.0) { if (timePassed() >= threshold) throw TimeOutException() }
private class TimeOutException : RuntimeException()

private fun solve(input: List<List<Int>>, toVisualize: MutableList<Any>?): String {
	if (VERBOSE) log = PrintWriter(File("current~.log").writer(), true)
	timeStart = System.currentTimeMillis()

	val n = input.size
	var a = input.flatten().toIntArray()

	infix fun Int.with(that: Int) = this * n + that
	fun decode(code: Int) = code / n to code % n
	fun dist(v: Int, u: Int): Int {
		val (yv, xv) = decode(v)
		val (yu, xu) = decode(u)
		return max(abs(yv - yu), abs(xv - xu))
	}

	fun score(path: List<Int>) = path.withIndex().sumOf { a[it.value].toLong() * it.index }

	fun knightStipe(yFrom: Int, yTo: Int, even: Boolean): List<Int> {
		val (yStart, yEnd) = if (even) (yFrom to yTo - 1) else (yTo - 1 to yFrom)
		val inf = Int.MAX_VALUE / 2
		val dp = List(n) { IntArray(yTo - yFrom) { -inf } }
		val how = List(n) { IntArray(yTo - yFrom) }
		dp[0][yStart - yFrom] = a[yStart with 0]
		for (x in 1 until n) {
			for (y in yFrom until yTo) {
				val aHere = a[y with x]
				for (yy in y - 1..y + 1) {
					if (yy == y && x % 2 == 1) continue
					if (yy in yFrom until yTo && dp[x - 1][yy - yFrom] + aHere > dp[x][y - yFrom]) {
						dp[x][y - yFrom] = dp[x - 1][yy - yFrom] + aHere
						how[x][y - yFrom] = yy
					}
				}
			}
		}
		val path = IntArray(n)
		var y = yEnd
		for (x in n - 1 downTo 0) {
			path[x] = y with x
			y = how[x][y - yFrom]
		}
		return if (even) path.toList() else path.reversed()
	}

	fun byKnight(magic: Int): List<Int> {
		val path = mutableListOf<Int>()
		val count = n / 2 - 1 - magic
		fun tick(i: Int) = 1 + ((n - 2) * i / count).let { it - it % 2 }
		for (z in 0 until count) {
			val yFrom = tick(z)
			val yTo = tick(z + 1)
			path.addAll(knightStipe(yFrom, yTo, z % 2 == 0))
		}
		path.reverse()
		path.zipWithNext { a, b ->
			require(dist(a, b) == 1) { decode(a) to decode(b) }
		}
		val pathSet = path.toMutableSet()
		for (x in 0 until n step 2) {
			val yOrder = if (x % 4 == 0) (0 until n) else (n - 1 downTo 0)
			for (y in yOrder) {
				val vs = listOf(y with x, y with x + 1)
					.filter { it !in pathSet }
				path.addAll(if (y != 0 && y != n - 1) vs.sortedByDescending { a[it] } else vs)
			}
		}
		return path.reversed()
	}
	val answers = List(8) { byKnight(it) }
	var ans = answers.maxBy(::score)
	val score = score(ans)

	a = input.reversed().flatten().toIntArray()
	val answers2 = List(8) { byKnight(it) }
	val ans2 = answers2.maxBy(::score)
	val score2 = score(ans2)
	if (score2 > score) {
		ans = ans2.map { v ->
			val (y, x) = decode(v)
			n - 1 - y with x
		}
	}
	val output = ans.joinToString("\n") { decode(it).toList().joinToString(" ") }

	try {
		checkTimeLimit()
	} catch (_: TimeOutException) {
	}
	log?.close()
	return output
}

private fun solveIO(`in`: BufferedReader, out: PrintWriter): List<Any>? {
	val toVisualize = if (SUBMIT) null else mutableListOf<Any>()
	val n = `in`.readInt()
	val a = List(n) { `in`.readInts() }
	out.println(solve(a, toVisualize))
	out.close()
	return toVisualize
}

val DX = intArrayOf(1, 0, -1, 0)
val DY = intArrayOf(0, 1, 0, -1)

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
