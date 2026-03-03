//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite a operação:")
    val operacao = readln()

    val partes = operacao.trim().split(" ")

    if (partes.size != 3) {
        println("formato invalido, use: numero operador numero!")
        return
    }
    val numero1 = partes[0].toInt()
    val operador = partes[1]
    val numero2 = partes[2].toInt()

    if (numero1 == null || numero2 == null) {
        println("Digite numeros validos")
        return
    }

    val resultado = when(operador){
        "+" -> numero1 + numero2
        "-" -> numero1 - numero2
        "*" -> numero1 * numero2
        "/" -> {
            if (numero2.toDouble() != 0.0) numero1 / numero2
            else {
                println("Divisão por zero!")
                return
            }
        }
        else -> {
            println("Operador inválido! Use +, -, * ou /")
            return
        }
    }
    

    print(resultado)



}