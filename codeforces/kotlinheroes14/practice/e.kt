package codeforces.kotlinheroes14.practice

import kotlin.random.Random

private fun solve() {
	val (n, m1, m2) = readInts()
	val (edges1, edges2) = listOf(m1, m2).map { m ->
		List(m) { readInts().map { it - 1 }.toPair() }
	}
	val dsu2 = DisjointSetUnion(n)
	for ((v, u) in edges2) dsu2.unite(v, u)
	var ans = 0
	val dsu = DisjointSetUnion(n)
	for ((v, u) in edges1) {
		if (dsu2[v] != dsu2[u]) {
			ans++
			continue
		}
		dsu.unite(v, u)
	}
	for ((v, u) in edges2) if (dsu[v] != dsu[u]) {
		ans++
		dsu.unite(v, u)
	}
	println(ans)
}

class DisjointSetUnion(n: Int) {
	val p: IntArray = IntArray(n) { it }
	val r = Random(566)
	operator fun get(v: Int): Int = if (p[v] == v) v else { p[v] = get(p[v]); p[v] }
	fun unite(v: Int, u: Int) = if (r.nextBoolean()) p[get(v)] = get(u) else p[get(u)] = get(v)
}

private fun <T> List<T>.toPair() = get(0) to get(1)

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
