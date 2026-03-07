package codeforces.kotlinheroes14

private fun solve() {
	var k = readInt()
	val a = StringBuilder()
	val b = StringBuilder()
	if (k == 1) {
		a.append("*")
		b.append(".")
	} else {
		if (k % 5 == 1) {
			a.append("*.")
			b.append("..")
			k -= 3
		}
		while (k >= 5) {
			a.append(".*.")
			b.append("...")
			k -= 5
		}
		if (k == 3) {
			a.append(".*")
			b.append("..")
			k -= 3
		}
		if (k != 0) return println("NO")
	}

	println("YES\n${a.length}\n$a\n$b")
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
