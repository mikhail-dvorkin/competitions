package marathons.atcoder.ahc66_macroController

import java.io.*
import kotlin.math.abs
import kotlin.random.Random

private val TO_EVAL = (0 until 100)
private val EVALUATOR: (() -> Unit)
		= { marathons.utils.evaluate(marathons.utils.atcoder.atcoderVisualizer(::solveIO), TO_EVAL) } //TESTING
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

fun searchMacros(n: Int, f: (String) -> Int) {
	val random = Random(566)
	val memo = mutableMapOf<String, Int>()
	fun doAllTasks(macro: String) = memo.getOrPut(macro) { f(macro) }

	info { " base" + doAllTasks("") }
	val macrosSet = mutableSetOf<String>()
	for (y in 1 until n / 2 + 3) for (z in 1 until n / 2 + 3) {
		if (y + z + 1 <= n) {
			macrosSet.add("F".repeat(y) + "R" + "F".repeat(z))
			macrosSet.add("F".repeat(y) + "L" + "F".repeat(z))
		}
		for (x in 0..1) for (t in 0..1) if (x + y + z + t + 3 <= n + 4) {
			macrosSet.add("F".repeat(x) + "R" + "F".repeat(y) + "L" + "F".repeat(z) + "R" + "F".repeat(t))
			macrosSet.add("F".repeat(x) + "L" + "F".repeat(y) + "R" + "F".repeat(z) + "L" + "F".repeat(t))
		}
	}
	val macros = macrosSet.shuffled(random)
	for (m in macros.take(1 shl 7)) doAllTasks(m)
	val goodLength = memo.minBy { it.value }.key.length
	for (m in macros.sortedBy { abs(it.length - goodLength) }
		.take(1 shl 9) //TESTING
	) doAllTasks(m)
	info { "tried${memo.size}" }
}

private fun solve(wallsVer: List<BooleanArray>, wallsHor: List<BooleanArray>, tasksIn: List<List<Int>>, operationsLimit: Int, toVisualize: MutableList<Any>?): String {
	if (VERBOSE) log = PrintWriter(File("current~.log").writer(), true)
	timeStart = System.currentTimeMillis()
	val n = wallsVer.size
	info { "n$n" }
	info { "lim$operationsLimit" }

	infix fun Int.with(that: Int) = this * n + that
	fun decode(code: Int) = code / n to code % n
	infix fun Int.withDir(dir: Int) = this * 4 + dir
	fun decodeDir(code: Int) = code / 4 to code % 4
	fun allDirs(cell: Int) = List(4) { cell withDir it }
	val nei = List(n * n) { cell -> IntArray(4) { dir ->
		val (y, x) = decode(cell)
		val yy = y + DY[dir]; val xx = x + DX[dir]
		if (yy !in 0 until n || xx !in 0 until n) return@IntArray -1
		if (y == yy && wallsVer[y][minOf(x, xx)]) return@IntArray -1
		if (x == xx && wallsHor[minOf(y, yy)][x]) return@IntArray -1
		yy with xx
	} }

	val tasks = tasksIn.map { (it[0] with it[1]) to (it[2] with it[3]) }
	val taskStarts = tasks.map { it.first }
	val taskEnds = tasks.map { it.second }
	val arrays = List(5) { IntArray(n * n * 4) }

	fun applyMove(position: Int, move: Char): Int {
		val (cell, dir) = decodeDir(position)
		return when (move) {
			'F' -> (nei[cell][dir].takeIf { it >= 0 } ?: cell) withDir dir
			'R' -> cell withDir (dir + 1) % 4
			'L' -> cell withDir (dir + 3) % 4
			else -> error("")
		}
	}
	fun applyMoves(position: Int, move: String) = move.fold(position, ::applyMove)

	var answer = ""
	var answerHow = "-"
	fun doAllTasks(macro: String): Int {
		checkTimeLimit()
		var macroOperations = 0
		fun countOperations(moves: String) = moves.sumOf { when (it) {
			'F' -> 1
			'R' -> 1
			'L' -> 1
			'P' -> macroOperations
			'S' -> 1
			'M' -> 0
			else -> error("")
		} }
		macroOperations = countOperations(macro)

		val graph = List(n * n * 4) { cell ->
			(moves.take(3).map { applyMove(cell, it) } + applyMoves(cell, macro)).toIntArray()
		}

		val goodPosition = mutableMapOf<Int, Int>()
		val taskMoves = List(tasks.size) { i ->
			val task = tasks[i]
			val (pStart, pEnd, moves) = bfsWith1Macro(graph, allDirs(task.first), allDirs(task.second), arrays).minBy { it.moves.length }
			goodPosition[task.first] = pStart
			goodPosition[task.second] = pEnd
			moves
		}

		val starts = taskStarts.map { goodPosition[it]!! }
		val ends = taskEnds.map { goodPosition[it]!! } + 0
		val bfsArray = ends.associateWith { bfsWith1Macro(graph, listOf(it), starts, arrays) }
		val cost = List(ends.size) { i -> IntArray(ends.size) { j ->
			if (j == ends.lastIndex) return@IntArray 0
			bfsArray[ends[i]]!![j].moves.length
		} }

		/**
		 * cost[i][j] = cost of putting (i, j)
		 * lastIndex = left-most fixed point, therefore cost[i][lastIndex] == 0
		 */
		val order = travelingSalesmanCycle(cost).let { order ->
			val i = order.indexOf(cost.lastIndex)
			order.drop(i + 1) + order.take(i)
		}

		var p = 0
		val sb = StringBuilder()
		for (i in order) {
			val bfsResult1 = bfsArray[p]!![i]
			sb.append(bfsResult1.moves).append("S")
			require(p == bfsResult1.positionStart)
			p = bfsResult1.positionEnd
			require(p == goodPosition[tasks[i].first])

			sb.append(taskMoves[i]).append("S")
			p = goodPosition[tasks[i].second]!!
		}
		require(!(sb.contains("P") && macro.isEmpty()))
		val s = sb.toString().replaceFirst("P", "M${macro}M")
		if (countOperations(s) > operationsLimit) return 2 * operationsLimit

		if (s.length < answer.length || answer.isEmpty()) {
			answer = s
			answerHow = macro
		}
		return s.length
	}

	try {
		searchMacros(n, ::doAllTasks)
	} catch (_: TimeOutException) {
		info { "TL" }
	}

	info { "ans${answer.length}_$answerHow" }
	log?.close()
	return answer
}

val moves = "FRLP"

data class BfsResult(val positionStart: Int, val positionEnd: Int, val moves: String)
var markTime = 0
fun bfsWith1Macro(graph: List<IntArray>, positionsStart: List<Int>, positionsEnd: List<Int>, arrays: List<IntArray>): List<BfsResult> {
	markTime++
	val (queue, dist, mark, prev, how) = arrays
	val positionsEndSet = positionsEnd.toSet()
	val result = mutableMapOf<Int, BfsResult>()
	var low = 0
	var high = 0
	for (positionStart in positionsStart) {
		if (positionStart in positionsEndSet) {
			result[positionStart] = BfsResult(positionStart, positionStart, "")
		}
		dist[positionStart] = 0
		mark[positionStart] = markTime
		queue[high++] = positionStart
	}
	while (result.size < positionsEnd.size) {
		val v = queue[low++]
		val neiV = graph[v]
		require(neiV.size == 4)
		for (uIndex in 0 until 4) {
			val u = neiV[uIndex]
			if (mark[u] == markTime) continue
			mark[u] = markTime
			dist[u] = dist[v] + 1
			prev[u] = v
			how[u] = uIndex
			queue[high++] = u
			if (u in positionsEndSet && result[u] == null) {
				val sb = StringBuilder()
				var w = u
				while (dist[w] != 0) {
					sb.append(moves[how[w]])
					w = prev[w]
				}
				require(dist[u] == sb.length)
				result[u] = BfsResult(w, u, sb.reversed().toString())
			}
		}
	}
	return positionsEnd.map { result[it]!! }
}

fun travelingSalesmanCycle(cost: List<IntArray>): IntArray {
	val n = cost.size
	val matching = hungarian(cost)
	val mark = BooleanArray(n)
	while (true) {
		mark.fill(false)
		var j = 0
		do {
			mark[j] = true
			j = matching[j]
		} while (j != 0)
		if (mark.all { it }) break
		var bestPenalty = Int.MAX_VALUE; var bestI = -1; var bestJ = -1
		for (i in mark.indices) if (mark[i]) for (j in mark.indices) if (!mark[j]) {
			val penalty = cost[i][matching[j]] + cost[j][matching[i]] - cost[i][matching[i]] - cost[j][matching[j]]
			if (penalty < bestPenalty) {
				bestPenalty = penalty; bestI = i; bestJ = j
			}
		}
		val t = matching[bestI]; matching[bestI] = matching[bestJ]; matching[bestJ] = t
	}
	val answer = IntArray(n)
	for (i in 1 until n) {
		answer[i] = matching[answer[i - 1]]
	}
	return answer
}

val DY = intArrayOf(0, 1, 0, -1)
val DX = intArrayOf(1, 0, -1, 0)

const val infty = Int.MAX_VALUE / 2
@Suppress("DuplicatedCode")
fun hungarian(matrix: List<IntArray>): IntArray {
	var e = matrix
	val ans = IntArray(e.size) { -1 }
	if (e.isEmpty() || e[0].isEmpty()) return ans
	var swap = false
	if (e.size > e[0].size) {
		swap = true
		val f = List(e[0].size) { IntArray(e.size) }
		for (i in e.indices) for (j in e[0].indices) f[j][i] = e[i][j]
		e = f
	}
	val n1 = e.size
	val n2 = e[0].size
	val u = IntArray(n1 + 1)
	val v = IntArray(n2 + 1)
	val p = IntArray(n2 + 1)
	val way = IntArray(n2 + 1)
	for (i in 1..n1) {
		p[0] = i
		var j0 = 0
		val minV = IntArray(n2 + 1) { infty }
		val used = BooleanArray(n2 + 1)
		do {
			used[j0] = true
			val i0 = p[j0]
			var j1 = 0
			var delta = infty
			for (j in 1..n2) {
				if (!used[j]) {
					val cur = e[i0 - 1][j - 1] - u[i0] - v[j]
					if (cur < minV[j]) {
						minV[j] = cur
						way[j] = j0
					}
					if (minV[j] < delta) {
						delta = minV[j]
						j1 = j
					}
				}
			}
			for (j in 0..n2) {
				if (used[j]) {
					u[p[j]] += delta
					v[j] -= delta
				} else {
					minV[j] -= delta
				}
			}
			j0 = j1
		} while (p[j0] != 0)
		do {
			val j1 = way[j0]
			p[j0] = p[j1]
			j0 = j1
		} while (j0 > 0)
	}
	for (j in 1..n2) {
		if (p[j] > 0) {
			if (swap) {
				ans[j - 1] = p[j] - 1
			} else {
				ans[p[j] - 1] = j - 1
			}
		}
	}
	return ans
}

private fun solveIO(`in`: BufferedReader, out: PrintWriter): List<Any>? {
	val toVisualize = if (SUBMIT) null else mutableListOf<Any>()
	val (n, tasksCount, movesLimit) = `in`.readInts()
	val wallsVer = List(n) { `in`.readln().map { it == '1' }.toBooleanArray() }
	val wallsHor = List(n - 1) { `in`.readln().map { it == '1' }.toBooleanArray() }
	val tasks = List(tasksCount) { `in`.readInts() }
	out.println(solve(wallsVer, wallsHor, tasks, movesLimit, toVisualize))
	out.close()
	return toVisualize
}

fun BufferedReader.readln() = readLine()!!
fun BufferedReader.readStrings() = readln().split(" ")
fun BufferedReader.readInt() = readln().toInt()
fun BufferedReader.readInts() = readStrings().map { it.toInt() }

private inline fun log(msg: () -> Any?) { log?.println(msg()) }
private inline fun info(msg: () -> Any?) { if (VERBOSE) msg().also { print("$it\t"); log { it } } }

fun main() {
	@Suppress("USELESS_ELVIS", "UNNECESSARY_SAFE_CALL")
	EVALUATOR?.invoke()
		?: solveIO(System.`in`.bufferedReader(), PrintWriter(System.out))
}
