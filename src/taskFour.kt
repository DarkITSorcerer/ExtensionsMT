/** 4.	Написать функцию получения квадратного корня из целого числа.
 */
fun main() {
    val num = 15
    println(num.getSqrt())
}

fun Int.getSqrt(): Int {
    for (i in 0..this) {
        if (i * i == this) return i
    }
    return 0
}