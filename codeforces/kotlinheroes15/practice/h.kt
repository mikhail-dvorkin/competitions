package codeforces.kotlinheroes15.practice

/**
 * 1 2		3
 * 2 3…4	5…6
 * 3 4…6	7…9
 * 4 5…8	9…12
 * 5 6…10	11…15
 * no 1, 2, 4
 *
 * 1 2 3…4		6…7
 * 2 3…4 4…8	9…14
 * 3 4…6 5…12	12…21
 * 4 5…8 6…16	15…28
 * no 1…5, 8
 */
private fun solve(n: Int, k: Int): IntArray? {
	val a = IntArray(k) { it + 1 }
	val basicSum = a.sumOf { it.toLong() }.coerceAtMost(n + 1L).toInt()
	if (basicSum > n) return null
	val addEvenly = (n - basicSum) / k
	for (i in a.indices) a[i] += addEvenly
	var toAdd = n - basicSum - addEvenly * k
	while (toAdd > 0) {
		val i = (k - 1 downTo 1).firstOrNull { i -> a[i] < 2 * a[i - 1] } ?: break
		val add = minOf(2 * a[i - 1] - a[i], toAdd)
		a[i] += add
		toAdd -= add
	}
	return a.takeIf { toAdd == 0 }
}

private fun solve() {
	val (n, k) = readInts()
	val a = solve(n, k) ?: return println("NO")
	println("YES")
	println(a.joinToString(" "))
}

fun research() {
	for (k in 1..4) for (n in 1..42) println("$k $n\t${solve(n, k)?.contentToString()}")
}

fun main() = repeat(1) { solve() }

private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
