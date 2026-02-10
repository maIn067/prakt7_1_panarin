import java.lang.NumberFormatException

fun main(){
    try{
        println("Введите N:")
        val n = readln().toInt()
        if (n < 0){
            println("Число должно быть положительным!")
            return
        }
        println("Введите M:")
        val m = readln().toInt()
        if (m < 0){
            println("Число должно быть положительным!")
            return
        }
        println("Введите член прогрессии с номером N:")
        val an = readln().toDouble()
        if (an < 0){
            println("Число должно быть положительным!")
            return
        }
        println("Введите член прогрессии с номером M: ")
        val am = readln().toDouble()
        if (m >= n){
            println("М должно быть меньше N")
            return
        }
        else if (am < 0){
            println("Число должно быть положительным!")
            return
        }
        val d = (an - am) / (n - m)
        val count = n - m + 1
        val sum = (count * (am + an)) / 2.0
        println("Сумма с $m по $n: ${"%.2f".format(sum)}")

    }catch (e: NumberFormatException){
        println("Ошибка: введен неверный тип данных")
    }

}