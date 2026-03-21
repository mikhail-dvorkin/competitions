package codeforces.kotlinheroes14

private fun solve() {
	readInt()
	val a = readInts()

	val m = a.count { it == -1 } + 1
	val cnk = List(m) { n -> ModularHArray(n + 1) { cnk(n, it) } }
	val stirling2 = stirling2Table(m)

	fun fill(empty: Int, i: Int): ModularH {
		var result = 0.toModularUnsafe()
		val easy = (a.size - i).toModularUnsafe()
		var k = 1.toModularUnsafe()
		for (small in empty downTo i) {
			result += k * stirling2[small][i] * factorial(i) * cnk[empty][small]
			k *= easy
		}
		return result
	}
	val fill = List(m) { empty -> ModularHArray(empty + 1) { fill(empty, it) } }

	var empty = 0
	val unseen = (0..a.size).toSortedSet()
	for (x in a) {
		if (x == -1) empty++
		unseen.remove(x)
		val possible = unseen.take(empty + 1)
		var ans = 0.toModularUnsafe()
		for (i in possible.indices) {
			ans += fill[empty][i] * possible[i].toModularUnsafe()
		}
		print("$ans ")
	}
}

private fun stirling2Table(size: Int): List<ModularHArray> {
	val stirling2 = List(size) { ModularHArray(size) { 0.toModularUnsafe() } }
	stirling2[0][0] = 1.toModularUnsafe()
	for (n in stirling2.indices) for (k in 1..n) {
		stirling2[n][k] = stirling2[n - 1][k - 1] + stirling2[n - 1][k] * k.toModularUnsafe()
	}
	return stirling2
}

fun main() = repeat(1) { solve() }

//typealias Modular = Double; fun Number.toModular() = toDouble(); fun Number.toModularUnsafe() = toDouble()
//typealias ModularArray = DoubleArray; val ModularArray.data; get() = this
//private fun Double.inverse() = 1 / this

@JvmInline
@Suppress("NOTHING_TO_INLINE")
private value class ModularH(val x: Int) {
	companion object {
		const val M = 998244353; val MOD_BIG_INTEGER = M.toBigInteger()
	}
	inline operator fun plus(that: ModularH) = ModularH((x + that.x).let { if (it >= M) it - M else it })
	inline operator fun minus(that: ModularH) = ModularH((x - that.x).let { if (it < 0) it + M else it })
	inline operator fun times(that: ModularH) = ModularH((x.toLong() * that.x % M).toInt())
	inline operator fun div(that: ModularH) = times(that.inverse())
	inline fun inverse() = ModularH(x.toBigInteger().modInverse(MOD_BIG_INTEGER).toInt())
	fun pow(p: Int): ModularH = when {
		p < 0 -> this.inverse().pow(-p)
		p == 0 -> 1.toModularUnsafe()
		p == 1 -> this
		p % 2 != 0 -> this.times(this.pow(p - 1))
		else -> this.pow(p / 2).let { it.times(it) }
	}
	override fun toString() = x.toString()
}
private fun Int.toModularUnsafe() = ModularH(this)

@JvmInline
private value class ModularHArray(val data: IntArray) {
	operator fun get(index: Int) = data[index].toModularUnsafe()
	operator fun set(index: Int, value: ModularH) { data[index] = value.x }
}
private inline fun ModularHArray(n: Int, init: (Int) -> ModularH) = ModularHArray(IntArray(n) { init(it).x })

private val factorials = mutableListOf(1.toModularUnsafe())
private fun factorial(n: Int): ModularH {
	while (n >= factorials.size) factorials.add(factorials.last() * factorials.size.toModularUnsafe())
	return factorials[n]
}
private fun cnk(n: Int, k: Int) = factorial(n) / factorial(k) / factorial(n - k)

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
