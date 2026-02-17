/**
 * Clase que implementa una calculadora básica para la tarea de la Unidad 6.
 * * @author Tu Nombre y Apellidos
 * @version 1.0
 * @since 2026-02-17
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CalculadoraEjemplo {

    /** Primer operando */
    private double operando1;
    /** Segundo operando */
    private double operando2;
    /** Resultado de la operación */
    private double resultado;

    /**
     * Suma dos números.
     * @param a Primer número
     * @param b Segundo número
     * @return Resultado de la suma
     */
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     * Resta el segundo número del primero.
     * @param a Minuendo
     * @param b Sustraendo
     * @return Resultado de la resta
     */
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dos números.
     * @param a Factor 1
     * @param b Factor 2
     * @return Producto
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide el primer número por el segundo.
     * @param a Dividendo
     * @param b Divisor
     * @return Cociente
     */
    public double dividir(double a, double b) {
        if (b == 0) return 0;
        return a / b;
    }

    public static void main(String[] args) {
        CalculadoraEjemplo calc = new CalculadoraEjemplo();
        System.out.println("Segunda versión para control de versiones");
        System.out.println("Suma: " + calc.sumar(10, 5));
        System.out.println("Resta: " + calc.restar(10, 5));
        System.out.println("Multiplicacion: " + calc.multiplicar(10, 5));
        System.out.println("Division: " + calc.dividir(10, 5));
    }
}
