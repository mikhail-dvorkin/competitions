package codeforces.kotlinheroes14.practice

private fun solve() {
	val s = readln().map { it - '0' }
	val r = s.sum() % 9
	val canAdd2 = minOf(s.count { it == 2 }, 8)
	val canAdd6 = minOf(s.count { it == 3 }, 2)
	for (add2 in 0..canAdd2) for (add6 in 0..canAdd6) {
		if ((r + add2 * 2 + add6 * 6) % 9 == 0) return println("YES")
	}
	println("NO")
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
