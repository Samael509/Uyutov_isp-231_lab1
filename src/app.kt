fun main() {

    var game = "skyrim"
    var number = 2
    var pi1 = 3.14
    var alphabet = "A"

    println(game)
    println(number)
    println(pi1)
    println(alphabet)
    //3
    val pi = 3.14
    val radius = 5
    println(pi*radius*radius)
    //4
    val name = readln()
    val year = readln().toInt()
    println("${name}, вам ${2025-year} лет")

    //5
    val num1 = readln().toInt()
    val num2 = readln().toInt()
    println("${num1} - ${num2} = ${num1-num2}")
    println("${num1} + ${num2} = ${num1+num2}")
    println("${num1} * ${num2} = ${num1*num2}")
    println("${num1} / ${num2} = ${num1/num2}")

    //6
    val chislo = readln().toInt()
    var cifra1 = chislo/100
    var cifra2 = chislo/10%10
    var cifra3 = chislo%10
    println(cifra1+cifra2+cifra3)

    //7
    val razdelitel = readln()
    val sym1 = readln()
    val sym2 = readln()
    val sym3 = readln()
    println(sym1 + razdelitel + sym2 + razdelitel + sym3)
    //8
    var numb = readln().toInt()
    println(numb)
    numb++
    println(numb)
    numb++
    println(numb)

    //9
    val rev_num = readln().toInt()
    var rev1 = rev_num/100
    var rev2 = rev_num/10%10
    var rev3 = rev_num%10
    var str1 = rev1.toString()
    var str2 = rev2.toString()
    var str3 = rev3.toString()
    var reverse = str3 + str2 + str1
    var result = reverse.toInt()
    println(result)

    //10
    var enter = readln().toInt()
    var result2 = enter/100%10
    println(result2)



}