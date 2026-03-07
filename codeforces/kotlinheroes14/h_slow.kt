package codeforces.kotlinheroes14

private fun solve() {
	readInt()
	val a = readInts()
	var empty = 0
	val seen = mutableSetOf<Int>()
	val unseen = (0..a.size).toSortedSet()

	val m = a.count { it == -1 } + 1
	val stirling = List(m) { ModularHArray(m) { 0.toModularUnsafe() } }
	val cover = List(m) { ModularHArray(m) { 0.toModularUnsafe() } }
	val cnk = List(m) { ModularHArray(m) { 0.toModularUnsafe() } }
	for (n in 0 until m) {
		stirling[n][n] = 1.toModularUnsafe()
		cover[n][n] = factorial(n)
		for (k in 1..n) {
			stirling[n][k] = stirling[n - 1][k - 1] + stirling[n - 1][k] * k.toModularUnsafe()
		}
		cnk[n][0] = 1.toModularUnsafe()
		cnk[n][n] = 1.toModularUnsafe()
		for (k in 1..<n) {
			cnk[n][k] = cnk[n - 1][k - 1] + cnk[n - 1][k]
		}
		for (k in 0..n) {
			cover[n][k] = stirling[n][k] * factorial(k)
		}
	}

	for (k in a.indices) {
		if (a[k] == -1) {
			empty++
		} else {
			seen.add(a[k])
			unseen.remove(a[k])
		}
		val possible = unseen.take(empty + 1)
		var ans = 0.toModularUnsafe()
		for (i in possible.indices) {
			val x = possible[i].toModular()
			val easy = (unseen.size - i - 1 + seen.size).toModularUnsafe()
			var k = 1.toModularUnsafe()
			for (small in empty downTo i) {
				var r = k
				k *= easy
				r *= cover[small][i]
				r *= cnk[empty][small]
				r *= x
				ans += r
			}
		}
		print("$ans ")
	}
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
private fun Int.toModular() = ModularH(if (this >= 0) { if (this < ModularH.M) this else this % ModularH.M } else { ModularH.M - 1 - inv() % ModularH.M })
private fun Long.toModular() = ModularH((if (this >= 0) { if (this < ModularH.M) this else this % ModularH.M } else { ModularH.M - 1 - inv() % ModularH.M }).toInt())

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
private fun cnkSmallK(n: Long, k: Int): ModularH = if (k > 0) cnkSmallK(n - 1, k - 1) * n.toModular() / k.toModularUnsafe() else 1.toModularUnsafe()


private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
