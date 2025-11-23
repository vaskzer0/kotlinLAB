import java.util.Scanner

fun main() {
    println("Введите стоимость товара: ")
    val scanner = Scanner(System.`in`)
    val amount = scanner.nextFloat()
    println("Вы постоянный клиент: ")
    val ires = readLine()
    var post = true
    when {
        ires === "Y" -> post = true
        ires === "N" -> post = false
    }
    var discount = 0.0
    when {
        amount > 0 && amount <= 1000 -> discount = 0.0
        amount in 1001.0 .. 10000.0 -> discount = 100.0
        amount > 10001 -> discount = amount * 0.05
    }
    if (ires != null) {
        if (ires.contains("Y")) {
            discount += (amount - discount) * 0.01

        }
    }
    println("скидка: $discount")
    println(amount - discount)
}
