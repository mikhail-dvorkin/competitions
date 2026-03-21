package codeforces.kotlinheroes14

private fun solve() {
	readInt()
	val a = readInts()
	val zeros = a.count { it == 0 }
	var ans = fromZeros(zeros)
	val prev = mutableMapOf<Int, ModularF>()
	var leftZeros = 0
	for (i in a.indices) {
		if (a[i] == 0) {
			leftZeros++
			continue
		}
		ans += prev.getOrZero(a[i]) * fromZeros(zeros - leftZeros)
		prev.increase(a[i], fromZeros(leftZeros))
	}
	println(ans)
}

private fun fromZeros(zeros: Int) = 2.toModularUnsafe().pow(zeros)

fun main() = repeat(readInt()) { solve() }

//typealias Modular = Double; fun Number.toModular() = toDouble(); fun Number.toModularUnsafe() = toDouble()
//typealias ModularArray = DoubleArray; val ModularArray.data; get() = this
//private fun Double.inverse() = 1 / this

@JvmInline
@Suppress("NOTHING_TO_INLINE")
private value class ModularF(val x: Int) {
	companion object {
		const val M = 998244353; val MOD_BIG_INTEGER = M.toBigInteger()
	}
	inline operator fun plus(that: ModularF) = ModularF((x + that.x).let { if (it >= M) it - M else it })
	inline operator fun minus(that: ModularF) = ModularF((x - that.x).let { if (it < 0) it + M else it })
	inline operator fun times(that: ModularF) = ModularF((x.toLong() * that.x % M).toInt())
	inline operator fun div(that: ModularF) = times(that.inverse())
	inline fun inverse() = ModularF(x.toBigInteger().modInverse(MOD_BIG_INTEGER).toInt())
	fun pow(p: Int): ModularF = when {
		p < 0 -> this.inverse().pow(-p)
		p == 0 -> 1.toModularUnsafe()
		p == 1 -> this
		p % 2 != 0 -> this.times(this.pow(p - 1))
		else -> this.pow(p / 2).let { it.times(it) }
	}
	override fun toString() = x.toString()
}
private fun Int.toModularUnsafe() = ModularF(this)
private fun <K> MutableMap<K, ModularF>.getOrZero(key: K) = getOrDefault(key, 0.toModularUnsafe())
private fun <K> MutableMap<K, ModularF>.increase(key: K, add: ModularF) = put(key, getOrZero(key) + add)

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
