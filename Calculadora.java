package calculadora;
public class Calculadora {
static void main(String[] args) {
        
        CalculadoraMetodos casio = new CalculadoraMetodos();

        System.out.println("Suma 2 numeros: " + casio.sumar(15,20));
        System.out.println("Resta 2 numeros: " + casio.restar(15, 20));
        System.out.println("Multiplicacion 2 numeros: " + casio.multiplicar(15, 20));
        System.out.println("Division 2 numeros: " + casio.dividir(15, 20));

        System.out.println("Suma 3 numeros: " + casio.sumar(15, 20, 25));
        System.out.println("Resta 3 numeros: " + casio.restar(15, 20, 25));
        System.out.println("Multiplicacion 3 numeros: " + casio.multiplicar(15, 20, 25));

        System.out.println("Suma 4 numeros: " + casio.sumar(15, 20, 25, 30));
        System.out.println("Resta 4 numeros: " + casio.restar(15, 20, 25,30));
        System.out.println("Multiplicacion 4 numeros: " + casio.multiplicar(15, 20, 25, 30));
    }
    
}
