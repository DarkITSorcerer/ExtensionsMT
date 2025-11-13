/** 3.	Написать функцию расширения определения последнего индекса в строке.
 * */
fun main() {
    val word = "Сублимация"
    println(word.getLastIndex())
}
fun String.getLastIndex(): String{
    return "Последний индекс строки равен: ${this.lastIndex}"
}