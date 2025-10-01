package introducao

fun main() {
    val nome = "André";
    println("Olá, meu nome é $nome");

    var idade = 80;
    println("Eu tenho $idade anos!");
    idade = 90;
    println("Agora tenho $idade anos.");

    val pi: Double = 3.141598;
    val mensagem: String = "Bem-vindo ao Kotlin.";
    val isAtivo: Boolean = true;

    println("valor de pi é: $pi\nchegou mensagem pra você: $mensagem\nAtivo: $isAtivo");

    println("-- Tipos numéricos --");
    val inteiro: Int = 10;
    val longo: Long = 1000000000000L;
    val decimal: Float = 30.9f;
    val decimalDuplo: Double = 45.13;

    println("int: $inteiro\nlong: $longo\nfloat: $decimal\ndouble: $decimalDuplo")

    println("-- Funções --");

    saudacao("Jilberto", 34569);

    val destinatario = "João";
    saudarLegal(destinatario, nome, "Olá sou o $destinatario");

    println("a soma é: " + somar(90,30))
    println("multiplicação: " + multiplicar(10, 5))

}

fun saudacao(nome: String, idade: Int){
    println("função 1:\nOlá meu nome é $nome e eu tenho $idade anos.")
}

fun saudarLegal(destinatario: String, remetente: String, saudacao: String){
    println("função 2:\n$saudacao \nDe: $remetente\nPara: $destinatario");
}

fun somar(a: Int, b: Int): Int {
    return a+b;
}

fun multiplicar(a: Int, b:Int): Int = a * b;