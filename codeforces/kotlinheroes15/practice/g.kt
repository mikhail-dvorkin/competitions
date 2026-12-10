package codeforces.kotlinheroes15.practice

private fun solve() {
	val (n, m) = readInts()
	val nei = List(n) { mutableListOf<Int>() }
	repeat(m) {
		val (v, u) = readInts().map { it - 1 }
		nei[v].add(u); nei[u].add(v)
	}
	val color = IntArray(n) { -1 }
	fun dfs(v: Int) {
		for (u in nei[v]) {
			if (color[u] != -1) continue
			color[u] = 1 - color[v]
			dfs(u)
		}
	}
	color[0] = 0
	dfs(0)
	val ans = color.indices.groupBy { color[it] }.values.minBy { it.size }
	println(ans.size)
	println(ans.map { it + 1 }.joinToString(" "))
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
