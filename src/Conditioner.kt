fun main (){
	println("Please enter current temperature")
	var temperature = readln().toInt()
	var isConditionerOn = false
	val cold = temperature < 20
	val hot = temperature > 25
	if (hot) {
		isConditionerOn = true
		println("System message: It's hot right now. Turning on. Conditioner: $isConditionerOn")
	} else if (cold) {
		isConditionerOn = false
		println("System message: It's cold right now. Conditioner: $isConditionerOn")
	} else
		println("System message: Temperature $temperature is comfortable now. Turning off. Conditioner: $isConditionerOn")

	if (isConditionerOn){
		while (temperature > 20){
			temperature -= 1
			println(temperature)
		}
		isConditionerOn = false
		println("System message: Temperature $temperature is comfortable now. Turning off. Conditioner: $isConditionerOn")
	}
}