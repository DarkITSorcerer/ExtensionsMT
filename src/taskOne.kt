/**1.	Написать функцию расширения возведения в квадрат (степень) целого числа.
 */
fun main() {
    val number = 5
    println(number.getPowNum(3))
}
fun  Int.getPowNum(pow: Int) : Int{
    var result = 1
    for (i in 1..pow){
        result *= this
    }
    return result
}