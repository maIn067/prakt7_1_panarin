import java.lang.NumberFormatException

fun main(){
    try{
        println("Введите а:")
        val a = readln().toDouble()
        println("Введите b:")
        val b = readln().toDouble()
        println("Введите c:")
        val c = readln().toDouble()
        val avg = "%.2f".format ((a + b + c) / 3)
        val geom = "%.2f".format(Math.cbrt(a * b * c))
        println("Среднее арифмитическое: $avg")
        println("Среднее геометрическое: $geom")

    }catch (e: NumberFormatException){
        println("Ошибка: вы ввели неверный тип данных")
    }
}