import java.util.Scanner;

public class Main {

    static final int PLANTAS = 3;
    static final int PLAZAS = 5;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] aparcamiento = new int[PLANTAS][PLAZAS];

        leerEstadoPlazas(aparcamiento, teclado);
    }

    static void leerEstadoPlazas(int[][] aparcamiento, Scanner teclado) {
        for (int planta = 0; planta < PLANTAS; planta++) {
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                int estado;
                do {
                    System.out.print("Planta " + (planta + 1) + ", plaza " + (plaza + 1)
                            + " (0 = libre, 1 = ocupada): ");
                    estado = teclado.nextInt();
                } while (estado != 0 && estado != 1);
                aparcamiento[planta][plaza] = estado;
            }
        }
    }
}