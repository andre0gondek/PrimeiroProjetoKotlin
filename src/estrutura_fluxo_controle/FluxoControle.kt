package estrutura_fluxo_controle

fun main(){
    //decisão com if-else
    val numero = 9;

    if (numero < 0){
        println("O numero é negativo")
    }else if (numero > 0){
        println("o numero é positivo")
    }else println("o numero é zero")

    val idade = 18;
    val status = if(idade >= 18){
        "Adulto!"
    } else {
        "Menor de idade."
    }

    println("Status = $status")


    //decisão com when
    val diaDaSemana = 3;

    when (diaDaSemana){
        1->println("Segunda")
        2->println("Terça")
        3->println("Quarta")
        4->println("Quinta")
        5->println("Sexta")
        6->println("Sábado")
        7->println("Domingo")
        else -> ("Dia inválido")
    }

    val caractere = 'a';
    when(caractere){
        'a','e','i','o','u' -> println("A letra é uma vogal")
        else -> println("É uma consoante")
    }

    //repetição com for
    val frutas = listOf("maçã","banana","laranja","beterraba")
    for (fruta in frutas){
        println("eu gosto de $fruta")
    }

    for (i in 5 downTo 1 step 2){
        println("Contagem: $i")
    }

    //repetição com while
    var contador = 0

    while (contador < 5){
        println("While Contador = $contador")
        contador++
    }

    //repetição com do while
    var count = 0
    do {
        println("Do While Contador: $count")
        count++
    } while (count < 10)
}