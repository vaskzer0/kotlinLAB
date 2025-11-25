import java.util.Scanner
fun main() {

    println(formatTimeAgoInSeconds(30))
    println(formatTimeAgoInSeconds(80))
    println(formatTimeAgoInSeconds(3600))
    println(formatTimeAgoInSeconds(10000))
    println(formatTimeAgoInSeconds(86400))
    println("Введите время последнего захода вашего друга в секундах: ")
    val scanner = Scanner(System.`in`)
    val chislo = scanner.nextInt()
    if (chislo < 0){
        println("в сети")}
    else println(formatTimeAgoInSeconds(chislo))

}
fun formatTimeAgoInSeconds(secondsAgo: Int): String {
    return when {
        secondsAgo <= 60 -> "был(а) только что"
        secondsAgo <= 60 * 60 -> formatTimeAgoInMinutes((secondsAgo / 60).toInt())
        secondsAgo <= 24 * 60 * 60 -> formatTimeAgoInHours((secondsAgo / (60 * 60)).toInt())
        secondsAgo <= 2 * 24 * 60 * 60 -> "был(а) вчера"
        secondsAgo <= 3 * 24 * 60 * 60 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}
fun formatTimeAgoInMinutes(minutesAgo: Int): String {
    val minutesSuffix = when {
        minutesAgo % 10 == 1 && minutesAgo != 11 -> "у"
        minutesAgo % 10 in 2..4 && !(minutesAgo in 12..14) -> "ы"
        else -> ""
    }
    return "был(а) ${minutesAgo} минут$minutesSuffix назад"
}

fun formatTimeAgoInHours(hoursAgo: Int): String {
    val hoursSuffix = when {
        hoursAgo % 10 == 1 && hoursAgo != 11 -> "" // час
        hoursAgo % 10 in 2..4 && !(hoursAgo in 12..14) -> "а" // часа
        else -> "ов" // часов
    }
    return "был(а) ${hoursAgo} час${hoursSuffix} назад"

}
