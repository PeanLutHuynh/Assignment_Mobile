fun main(args: Array<String>) {
    Bai_6()
}

fun Bai_1(){
    val can = arrayOf("Canh", "Tân", "Nhâm", "Quý", "Giáp",
        "Ất", "Bính", "Đinh", "Mậu", "Kỷ")
    val chi = arrayOf("Thân", "Dậu", "Tuất", "Hợi", "Tý", "Sửu",
        "Dần", "Mão", "Thìn", "Tỵ", "Ngọ", "Mùi")

    val year: Int = 2005

    val canIndex = year % 10
    val chiIndex = year % 12
    println("Năm sinh $year là năm ${can[canIndex]} ${chi[chiIndex]}")
}

fun Bai_2(){
    print("Nhập độ dài: ")
    val canh = readLine()?.toInt() ?: 1
    for (i in 1..canh){
        for (j in 1 .. i){
            print("*")
        }
        println()
    }
}

fun Bai_3(){
    print("Nhập số thứ nhât: ")
    val num1 = readLine()?.toInt() ?: 1
    print("Nhập số thứ hai: ")
    val num2 = readLine()?.toInt() ?: 1
    val min = if (num1 <= num2) num1 else num2
    var result = 1
    for (i in 1..min) {
        if (num1 % i == 0 && num2 % i == 0) {
            result = i
        }
    }
    print("UCLN của 2 số $num1 và $num2 là: $result")
}

fun Bai_4() {
    print("Nhập số a: ")
    val a = readLine()?.toInt() ?: 1
    print("Nhập số b: ")
    val b = readLine()?.toInt() ?: 1
    print("Nhập số c: ")
    val c = readLine()?.toInt() ?: 1
    val max = maxOf(a, b, c)
    val min = minOf(a, b, c)
    println("Số lớn nhất giữa ba số $a, $b, $c là: $max")
    println("Số nhỏ nhất giữa ba số $a, $b, $c là: $min")
}

fun Bai_5() {
    print("Nhập chiều dài: ")
    val dai = readLine()?.toInt() ?: 1
    print("Nhập chiều rộng: ")
    val rong = readLine()?.toInt() ?: 1

    for (i in 1..rong) {
        for (j in 1..dai) {
            if (i == 1 || i == rong || j == 1 || j == dai) {
                print("*")
            } else {
                print(" ")
            }
        }
        println()
    }
}

fun Bai_6() {
    print("Nhập số a: ")
    val a = readLine()?.toInt() ?: 1
    var isPrime = true
    if (a < 2) {
        isPrime = false
    } else {
        for (i in 2..Math.sqrt(a.toDouble()).toInt()) {
            if (a % i == 0) {
                isPrime = false
                break
            }
        }
    }
    if (isPrime) {
        println("$a là số nguyên tố")
    } else {
        println("$a không phải là số nguyên tố")
    }
}