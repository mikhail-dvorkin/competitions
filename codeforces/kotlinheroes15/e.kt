package codeforces.kotlinheroes15

private fun solve() {
	val (_, k) = readLongs()
	val a = readInts().reversed()
	val ans = (-1..a.size).binarySearch { skip ->
		var take = 0L
		for (i in skip until a.size step (skip + 1)) {
			take += a[i]
		}
		take <= k
	}
	println(ans)
}

private fun IntRange.binarySearch(predicate: (Int) -> Boolean): Int {
	var (low, high) = this.first to this.last // must be false ... must be true
	while (low + 1 < high) (low + (high - low) / 2).also { if (predicate(it)) high = it else low = it }
	return high // first true
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
private fun readLongs() = readStrings().map { it.toLong() }
