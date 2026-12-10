package codeforces.kotlinheroes15

private fun solve() {
	val end = mutableMapOf<String, Long>()
	repeat(readInt()) {
		val ss = readStrings()
		val t = ss[0].toLong()
		val name = ss[2]
		if (ss[1] == "BUY") {
			val x = ss[3].toInt()
			end[name] = maxOf(end.getOrElse(name) { t }, t) + x
		} else {
			val e = end.getOrElse(name) { -1 }
			println(if (t < e) "YES" else "NO")
		}
	}
}

fun main() = repeat(1) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
