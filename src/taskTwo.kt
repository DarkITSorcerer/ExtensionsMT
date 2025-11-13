/** 2.	Написать функцию расширения конкатенации строк.
 */
fun main() {
    val stroke = "Шла, Саша! по шоссе, и сосала сушку"
    println(stroke.getConcatStroke())
}

fun String.getConcatStroke(): String {
    var stroke = this.split(".", ",", "!", "?", "/", ":", " ")
    stroke = stroke.filter { it != "" }
    val change = stroke[0]
    stroke = stroke.toMutableList()
    stroke[0] = stroke[stroke.lastIndex]
    stroke[stroke.lastIndex] = change
    var newStroke = StringBuilder(stroke.toString())
    newStroke.deleteAt(0)
    newStroke.deleteAt(newStroke.lastIndex)
    return newStroke.toString()
}
