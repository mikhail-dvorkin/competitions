package codeforces.kotlinheroes14

private fun solve() {
	readInt()
	val a = readInts()
	var ans = 2.toModularUnsafe().pow(a.count { it == 0 })
	val prev = mutableMapOf<Int, ModularF>()
	val rightZeros = IntArray(a.size + 1)
	for (i in a.lastIndex downTo 1) {
		rightZeros[i - 1] = rightZeros[i] + if (a[i] == 0) 1 else 0
	}
	var leftZeros = 0
	for (i in a.indices) {
		if (a[i] == 0) {
			leftZeros++
			continue
		}
		val p = prev[a[i]] ?: 0.toModularUnsafe()
		ans += p * 2.toModularUnsafe().pow(rightZeros[i])
		prev[a[i]] = (prev[a[i]] ?: 0.toModularUnsafe()) + 2.toModularUnsafe().pow(leftZeros)
	}
	println(ans)
}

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

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
