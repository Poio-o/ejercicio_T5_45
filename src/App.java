public class App {
    public static void main(String[] args) throws Exception {
        long numCompleto = Long
                .parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        int posCambio = Integer.parseInt(System.console().readLine("Introduzca la posición dentro del número: "));
        int numCambio = Integer.parseInt(System.console().readLine("Introduzca el nuevo dígito: "));
        int longitud = 0;
        int longitud1 = 0;
        int longitud2 = 0;
        long aux = numCompleto;

        while (aux != 0) {
            longitud++;
            aux /= 10;
        }

        long divisor = (long) Math.pow(10, longitud - posCambio + 1);

        long num1 = numCompleto / (divisor / 10);
        long num2 = numCompleto % (divisor / 10);

        long aux1 = num1;
        long aux2 = num2;
        while (aux1 != 0) {
            longitud1++;
            aux1 /= 10;
        }
        while (aux2 != 0) {
            longitud2++;
            aux2 /= 10;
        }

        num1 = numCompleto / (long) (divisor * Math.pow(10, longitud - (longitud1 + longitud2)));

        long numFin = (long) (num1 * Math.pow(10, longitud2 + 1)) + num2 + (long) (numCambio * Math.pow(10, longitud2));

        System.out.println(numFin);
    }
}
