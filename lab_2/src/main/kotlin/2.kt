import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    var Vkchel = 0
    var limitMae = 0
    var limitMas = 0
    var limitVisa = 0
    var limitMir = 0
    var menyai = false
    do{
    println("Выберите способ перевода:")
    println("1: MasterCard" +
            "  2: Maestro" +
            "  3: Visa" +
            "  4: Мир" +
            "  5: VK Pay")

    val card = scanner.nextInt()
    println("Введите сумму перевода:")
    val amount = scanner.nextInt()
    when(card) {
        1, 2 -> {
            if (amount >= 150000  || limitMae >= 600000 || limitMas >= 600000){
                println("Операция не может быть выполнена, превышен лимит на перевод")
            }
            else {
                if (amount !in 300..75000) {
                        val amount2 = amount * 0.6 + 20
                        val amount3 = amount + amount2
                        println("Ваша комиссия будет составлять: $amount2")
                        println("Ваш перевод с комиссией будет составлять: $amount3")
                        if (card === 1){
                            limitMas += amount}
                        else limitMae += amount}
                    else {
                        println("Сумма перевода остаётся неизменной: $amount")
                    }
                }
        }
        3, 4 -> {
                if (amount >= 150000  || limitVisa >= 600000 || limitMir >= 600000){
                    println("Операция не может быть выполнена, превышен лимит на перевод")}
                    else{
                        var percent = (amount * 0.75) / 100
                        if (percent < 35){
                            percent = 35.0
                        }
                        val final = amount + percent
                        println("сумма перевода составляет: $final")
                        if (card === 3){
                            limitVisa += amount}
                        else limitMir += amount}
                    }
        5 -> {
            if (amount > 15000 || Vkchel >= 40000) {
                println("Операция не может быть выполнена, превышен лимит на перевод")
            }
            else {
                println("Сумма перевода неизменна.")
                Vkchel += amount
            }
        }
        else -> println("Нет в списке.")
        }
        println("Хотите сделать перевод? Да/Нет")
        val otvet = readLine()?.trim().orEmpty()

        when(otvet) {
            "Да" -> menyai = true
            "Нет" -> {
                menyai = false
                break
            }
            else -> { println("Непонятный ответ. Повторите попытку.")
                continue}
            }
        if(menyai) {
            println("Продолжаем...")
            continue
        }
    }
    while (menyai === true)
}//main