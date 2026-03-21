package codeforces.kotlinheroes14

private fun solve() {
	var k = readInt()
	val a = StringBuilder()
	val b = StringBuilder()

	fun add(s: String, t: String) {
		a.append(s)
		b.append(t)
		k -= (s + t).count { it == '.' }
	}

	if (k == 1) add("*", ".")
	if (k % 5 == 1) add("*.", "..")
	while (k >= 5) add(".*.", "...")
	if (k == 3) add(".*", "..")

	if (k != 0) return println("NO")
	println("YES\n${a.length}\n$a\n$b")
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
