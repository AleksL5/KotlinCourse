fun main() {
	val firstNumber = readln().toInt()
	val symbol = readln()
	val secondNumber = readln().toInt()

	when (symbol) {
		"*" -> println(firstNumber * secondNumber)
		"/" -> println(firstNumber / secondNumber)
		"+" -> println(firstNumber + secondNumber)
		"-" -> println(firstNumber - secondNumber)
		else -> println("Please enter correct symbol")
	}
	
}
