// Lógica para restar dos números en Java

public class resta {

    //Método que devuelve la resta de dos números.
    public static int restar(int a, int b) {
        return a - b;
    }

    //Método principal para probar la función
    public static void main(String[] args) {
        int resultado = restar(5, 2);
        System.out.println("Prueba de resta:");
        System.out.println("5 - 2 = " + resultado);
    }
}
