import java.lang.NumberFormatException
import kotlin.math.abs
import kotlin.math.atan
import kotlin.math.exp
import kotlin.math.sqrt

//пример 1
fun main() {
    try {
        println("Введите X:")
        val x = readln().toDouble()
        println("Введите Y:")
        val y = readln().toDouble()
        println("Введите Z:")
        val z = readln().toDouble()
        val denominator = (1 + (x * x / 2) + (y * y / 4))
        if (denominator == 0.0){
            println("знаменатель не может быть равен нулю")
        }
        val a = (sqrt(abs(x - 1)) - Math.cbrt(abs(y))) / denominator
        val b = x * (atan(z) + exp(-(x + 3)))
        println("a = ${"%.2f".format(a)}")
        println("b = ${"%.2f".format(b)}")

    }catch (e: NumberFormatException){
        println("Ошибка: введен неверный тип данных")
    }

}