package codeforces.kotlinheroes15

private fun solve() {
	val (n, k) = readInts()
	val a = readInts()
	var ans = a.count { it == 0 }
	val countNonTwos = IntArray(n + 1)
	for (i in 0 until n) {
		countNonTwos[i + 1] = countNonTwos[i] + if (a[i] == 2) 0 else 1
	}
	val zs = a.indices.filter { a[it] == 0 }
	val cureLeft = IntArray(zs.size)
	val cureRight = IntArray(zs.size)
	for (i in zs.indices) {
		val zi = zs[i]
		val r = maxOf(zi - k, 0)
		cureLeft[i] = countNonTwos[r] - i
		val l = minOf(zi + k + 1, n)
		cureRight[i] = countNonTwos[n] - countNonTwos[l] + i
	}
	val qm = QueueMin(zs.size)
	var j = 0
	if (zs.isNotEmpty()) qm.push(cureLeft[0])
	for (i in zs.indices) {
		while (j + 1 < zs.size && zs[j + 1] - zs[i] <= k) {
			qm.push(cureLeft[j + 1])
			j++
		}
		val cur = zs.size - 1 + qm.min() + cureRight[i]
		ans = minOf(ans, cur)
		qm.pop()
	}
	/*
	for (i in zs.indices) for (j in i until zs.size) {
		if (zs[j] - zs[i] > k) break
//		val allowZeroes = j - i + 1
//		val cureZeroes = zs.size - allowZeroes
//		val cur = cureZeroes + cureLeft[j] + cureRight[i]
		val cur = zs.size - 1 + cureLeft[j] + cureRight[i]
		ans = minOf(ans, cur)
	}
	 */
	println(ans)
}

class QueueMin(maxSize: Int) {
	var a: StackMin
	var b: StackMin

	init {
		a = StackMin(maxSize)
		b = StackMin(maxSize)
	}

	fun push(v: Int) {
		a.push(v)
	}

	fun min(): Int {
		return kotlin.math.min(a.min(), b.min())
	}

	fun pop(): Int {
		if (b.size() == 0) {
			while (a.size() > 0) {
				b.push(a.pop())
			}
		}
		return b.pop()
	}
}

class StackMin(maxSize: Int) {
	var a: IntArray
	var min: IntArray
	var size: Int

	init {
		a = IntArray(maxSize)
		min = IntArray(maxSize)
		size = 0
	}

	fun push(v: Int) {
		a[size] = v
		if (size == 0) {
			min[size] = v
		} else {
			min[size] = kotlin.math.min(min[size - 1], v)
		}
		size++
	}

	fun size(): Int {
		return size
	}

	fun pop(): Int {
		size--
		return a[size]
	}

	fun min(): Int {
		if (size == 0) {
			return Int.MAX_VALUE
		}
		return min[size - 1]
	}
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
