package codeforces.kotlinheroes14.practice

private fun solve() {
	val (_, s, xLong) = readLongs()
	val x = xLong.toInt()

	fun withSum(a: List<Int>): Long {
		val scan = a.scan(0L, Long::plus)
		val count = mutableMapOf<Long, Int>()
		var ans = 0L
		for (sum in scan) {
			ans += count[sum - s] ?: 0
			count[sum] = (count[sum] ?: 0) + 1
		}
		return ans
	}

	fun solveWithoutLarge(a: List<Int>): Long {
		return withSum(a) - a.consecutive { it < x }.sumOf(::withSum)
	}

	val a = readInts()
	val withoutLarge = a.consecutive { it <= x }
	val ans = withoutLarge.sumOf(::solveWithoutLarge)
	println(ans)
}

private inline fun <T> Iterable<T>.consecutive(predicate: (T) -> Boolean): List<List<T>> {
	val ans = mutableListOf<List<T>>()
	val cur = mutableListOf<T>()
	for (x in this) {
		if (predicate(x)) {
			cur.add(x)
		} else {
			if (cur.isNotEmpty()) ans.add(cur.toList())
			cur.clear()
		}
	}
	if (cur.isNotEmpty()) ans.add(cur.toList())
	return ans
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
private fun readLongs() = readStrings().map { it.toLong() }
