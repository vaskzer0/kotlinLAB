import java.util.Scanner

fun main() {
    println("количество лайков:")
    val scanner = Scanner(System.`in`)
    val likes = scanner.nextInt()
    val likeWord = when {
        likes % 10 == 1 && likes % 100 != 11 -> "человеку"
        likes % 10 in 2..4 && (likes % 100 < 10 || likes % 100 > 20) -> "людям"
        else -> "людям..."
    }
    println("понравилось $likes $likeWord")
}
