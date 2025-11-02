public class App {
    public static void main(String[] args) throws Exception {
        int numeroIntoducido1 = Integer.parseInt(System.console().readLine("Introduzca un número entero positivo (relativamente grande): "));
        int numeroIntoducido2 = Integer.parseInt(System.console().readLine("Introduzca otro número (relativamente pequeño): "));

        System.err.printf("""
        Los números enteros positivos menores que %d que no son divisibles
        entre %d son los siguientes:
            """, numeroIntoducido1, numeroIntoducido2);

        System.out.println();

        for (int i = 1; i < numeroIntoducido1; i++) {
            if ((i  % numeroIntoducido2) != 0) {
                System.out.print(i+" ");
            }
        }
    }
}
