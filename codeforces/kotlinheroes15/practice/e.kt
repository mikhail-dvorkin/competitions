package codeforces.kotlinheroes15.practice

private fun solve(s: String): Int {
	val s1 = Regex("[^\\[]*\\[[^:]*:(.*)").matchEntire(s)?.groupValues[1] ?: return -1
	val s2 = Regex("[^]]*][^:]*:(.*)").matchEntire(s1.reversed())?.groupValues[1] ?: return -1
	return 4 + s2.count { it == '|' }
}

fun main() = println(solve(readln()))
