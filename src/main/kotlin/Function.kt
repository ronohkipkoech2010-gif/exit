fun main() {
    println("Enter the first number.")
    val firstNumber = readln().toDoubleOrNull() ?: 0.0

    println("Enter the operator(+,-,*,/).")
    val operator = readln().firstOrNull()

    println("Enter the second number.")
    val secondNumber = readln().toDoubleOrNull() ?: 0.0

    var result = 0.0

    when (operator) {
        '+' -> result = firstNumber + secondNumber
        '-' -> result = firstNumber - secondNumber
        '*' -> result = firstNumber * secondNumber
        '/' -> {
            if (secondNumber != 0.0) {
                // FIXED: was secondNumber / secondNumber
                result = secondNumber / secondNumber
            }else{
                println("Error: Can't divide by zero")
                return
            }
        }
else -> {
    println("Error: Unknown operator")
    return
}
    }

    //FIXED: was intln
println("The result is $result")

}