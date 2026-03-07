package codeforces.kotlinheroes14.practice

private fun solve() {
	val (n, m) = readInts()
	val nei = List(n) { mutableListOf<Int>() }
	val edges = mutableListOf<Triple<Int, Int, Int>>()
	repeat(m) {
		val (vIn, uIn, w) = readInts()
		val v = vIn - 1; val u = uIn - 1
		nei[v].add(u); nei[u].add(v)
		edges.add(Triple(minOf(v, u), maxOf(v, u), w))
	}

	val mark = BooleanArray(n)
	val tIn = IntArray(n)
	val fUp = IntArray(n)
	var time = 0

	val bridges = mutableSetOf<Pair<Int, Int>>()
	fun dfsBridges(v: Int, p: Int) {
		mark[v] = true
		tIn[v] = time
		fUp[v] = time
		time++
		for (u in nei[v]) {
			if (u == p) continue
			if (mark[u]) {
				fUp[v] = minOf(fUp[v], tIn[u])
				continue
			}
			dfsBridges(u, v)
			fUp[v] = minOf(fUp[v], fUp[u])
			if (fUp[u] > tIn[v]) {
				bridges.add(minOf(v, u) to maxOf(v, u))
			}
		}
	}
	for (v in 0 until n) if (!mark[v]) dfsBridges(v, -1)

	val (s, t, wAns) = edges.filter { (it.first to it.second) !in bridges }.minBy { it.third }

	mark.fill(false)
	val stack = mutableListOf<Int>()
	fun dfs(v: Int): Boolean {
		mark[v] = true
		stack.add(v)
		if (v == t) return true
		for (u in nei[v]) {
			if (mark[u] || v == s && u == t) continue
			if (dfs(u)) return true
		}
		stack.removeLast()
		return false
	}
	dfs(s)
	println("$wAns ${stack.size}")
	println(stack.map {it + 1}.joinToString(" "))
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
