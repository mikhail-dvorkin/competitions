package marathons.atcoder.ahc74_hackToTheFuture2027_layeredBarcodeDisplay //TESTING

import java.io.*

private const val IS_INTERACTIVE = true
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
	.let { it * marathons.utils.Evaluator.localTimeCoefficient((::solve).javaClass) } //TESTING
private var timeStart = 0L
private fun timePassed() = (System.currentTimeMillis() - timeStart) * 1.0 / TIME_LIMIT
private fun checkTimeLimit(threshold: Double = 1.0) { if (timePassed() >= threshold) throw TimeOutException() }
private class TimeOutException : RuntimeException()

private fun solve(`in`: BufferedReader, out: PrintWriter, toVisualize: MutableList<Any>?) {
	if (VERBOSE) log = PrintWriter(File("current~.log").writer(), true)
	timeStart = System.currentTimeMillis()
	debugNeeded = false

	val (n, sheetsAmount, targetsAmount, turns) = `in`.readInts()
	val targets = List(targetsAmount) { `in`.readln().map { it - '0' }.toIntArray().also {
		require(it.size == n)
		require(it.sum() == n / 2)
	} }
	val pixelState = IntArray(n) { i -> if (targets.sumOf { it[i] } * 2 < targetsAmount) 0 else 1 }
	val sheets = List(sheetsAmount) { IntArray(n) { -1 } }
	for (i in 0 until 2 * n) {
		sheets[i][i / 2] = (i % 2) xor pixelState[i / 2]
	}
	for (i in 2 * n until sheetsAmount) {
		targets[i - 2 * n].copyInto(sheets[i])
	}
	out.println(sheets.joinToString("\n") { sheet -> sheet.map { ".01"[it + 1] }.joinToString("") })

	val sheetId = IntArray(sheetsAmount) { it }
	val sheetWhere = IntArray(sheetsAmount) { it }
	val moves = mutableListOf<String>()
	fun moveDown(from: Int, to: Int) {
		val id = sheetId[from]
		moves.add("$id $to")
		val x = sheetWhere[id]
		require(x < to)
		for (i in x until to) sheetId[i] = sheetId[i + 1]
		sheetId[to] = id
		for (i in x..to) sheetWhere[sheetId[i]] = i
	}
	fun moveUp(from: Int, to: Int) {
		val id = sheetId[from]
		moves.add("$id $to")
		val x = sheetWhere[id]
		require(x > to)
		for (i in x downTo to + 1) sheetId[i] = sheetId[i - 1]
		sheetId[to] = id
		for (i in to..x) sheetWhere[sheetId[i]] = i
	}

	for (turn in 0 until turns) {
		val x = `in`.readInt()
		if (x == -1) break
		val t = targets[x]

		val personalInFront = if (sheetId[0] < 2 * n) 0 else 1
		val byPixel = personalInFront + (0 until n).sumOf { i -> if (pixelState[i] == t[i]) 0 else 1 }
		val pid = x + 2 * n
		val personally = if (pid < sheetsAmount) {
			val where = sheetWhere[pid]
			where - 2 * n + 3
		} else 3 * n

		if (byPixel <= personally) {
			if (personalInFront == 1) {
				moveDown(0, 2 * n)
			}
			for (i in 0 until n) {
				if (pixelState[i] == t[i]) continue
				moveDown(2 * i, 2 * i + 1)
				pixelState[i] = t[i]
			}
		} else {
			if (personalInFront == 1) {
				moveDown(0, sheetWhere[pid])
			}
			moveDown(2 * n - 2, sheetWhere[pid])
			moveDown(2 * n - 2, sheetWhere[pid] + 1)
			while (sheetWhere[pid] > 2 * n - 2) {
				moveDown(2 * n - 2, sheetWhere[pid] + 2)
			}
			moveUp(2 * n - 2, 0)
		}
		out.println("${moves.size}\n${moves.joinToString("\n")}")
		moves.clear()
	}
	log?.close()
}

private fun solveIO(`in`: BufferedReader, out: PrintWriter): List<Any>? {
	val toVisualize = if (SUBMIT) null else mutableListOf<Any>()
	solve(`in`, `out`, toVisualize)
	out.close()
	return toVisualize
}

fun BufferedReader.readln() = readLine()!!
fun BufferedReader.readStrings() = readln().split(" ")
fun BufferedReader.readInt() = readln().toInt()
fun BufferedReader.readInts() = readStrings().map { it.toInt() }

var debugNeeded = false
private inline fun log(msg: () -> Any?) { log?.println(msg()) }
private inline fun info(msg: () -> Any?) { if (VERBOSE) msg().also { print("$it\t"); log { it } } }
private fun oppa() = info { "OPPA" + Thread.currentThread().stackTrace[2].lineNumber }
private fun debug() { debugNeeded = true; info { "DEBUG" + Thread.currentThread().stackTrace[2].lineNumber } }

fun main() {
	@Suppress("USELESS_ELVIS", "UNNECESSARY_SAFE_CALL")
	EVALUATOR?.invoke()
		?: solveIO(System.`in`.bufferedReader(), PrintWriter(System.out, IS_INTERACTIVE))
}
