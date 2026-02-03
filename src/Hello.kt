import java.lang.NumberFormatException

fun main(){
    try{
    var name:Int
    println("введите имя:")
    name= readln()!!.toInt()

    println("здравствуйте, $name")

}catch (e:NumberFormatException){
    println("")

    }}