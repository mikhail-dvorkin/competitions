package codeforces.kotlinheroes15

private fun solve() {
	val (_, k) = readInts()
	val a = readInts()
	val countNonTwos = a.cumulativeCount { it < 2 }
	val zeros = a.indices.filter { a[it] == 0 }
	fun costLeft(i: Int) = countNonTwos.getCoerced(zeros[i] - k) - i
	fun costRight(i: Int) = i - countNonTwos.getCoerced(zeros[i] + k + 1)
	var ans = zeros.size
	val queue = QueueMin(zeros.size)
	var high = 1
	if (zeros.isNotEmpty()) queue.push(costLeft(0))
	for (low in zeros.indices) {
		while (high < zeros.size && zeros[high] - zeros[low] <= k) {
			queue.push(costLeft(high++))
		}
		val cur = zeros.size + countNonTwos.last() - 1 + queue.min() + costRight(low)
		ans = minOf(ans, cur)
		queue.pop()
	}
	println(ans)
}

private fun <T> List<T>.getCoerced(index: Int) = get(index.coerceIn(indices))
private fun <T> Iterable<T>.cumulativeCount(predicate: (T) -> Boolean) = scan(0) { acc, t -> acc + if (predicate(t)) 1 else 0 }
private fun <T> Iterable<T>.cumulativeSumOf(selector: (T) -> Long) = scan(0L) { acc, t -> acc + selector(t) }
private fun <T> Iterable<T>.cumulativeSumIntOf(selector: (T) -> Int) = scan(0) { acc, t -> acc + selector(t) }
private fun Iterable<Int>.cumulativeSum() = scan(0L, Long::plus)
private fun Iterable<Int>.cumulativeSumInt() = scan(0, Int::plus)

class QueueMin(maxSize: Int) {
	val a: StackMin = StackMin(maxSize)
	val b: StackMin = StackMin(maxSize)

	fun size() = a.size() + b.size()
	fun push(v: Int) = a.push(v)
	fun pop(): Int {
		if (b.size() == 0) while (a.size() > 0) b.push(a.pop())
		return b.pop()
	}
	fun min() = minOf(a.min(), b.min())
}

class StackMin(maxSize: Int) {
	val a: IntArray = IntArray(maxSize)
	val min: IntArray = IntArray(maxSize)
	var size: Int = 0

	fun size() = size
	fun push(v: Int) {
		min[size] = if (size == 0) v else minOf(min[size - 1], v)
		a[size++] = v
	}
	fun pop() = a[--size]
	fun min() = if (size == 0) Int.MAX_VALUE else min[size - 1]
}

fun main() = repeat(readInt()) { solve() }

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map { it.toInt() }
