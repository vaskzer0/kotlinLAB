import java.util.Scanner

fun main() {
    println("введите сумму перевода:")
    val scanner = Scanner(System.`in`)
    val amount = scanner.nextInt()
    val percent = (amount * 0.75) / 100
    val final = amount + percent
    println("сумма перевода составляет: $final")
}
