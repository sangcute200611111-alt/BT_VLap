fun main() {
    println("Bài 1: In các số từ 1 đến 10")
    for (i in 1..10) {
        print("$i ")
    }
    println("\n")

    println("Bài 2: Tính tổng từ 1 đến 100")
    var sum = 0
    for (i in 1..100) {
        sum += i
    }
    println("Kết quả tổng = $sum\n")

    println("Bài 3: In các số chẵn từ 1 đến 20")
    for (i in 2..20 step 2) {
        print("$i ")
    }
    println()
}