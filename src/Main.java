import java.util.Scanner;

public class Main {

    static final int PLANTAS = 3;
    static final int PLAZAS = 5;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] aparcamiento = new int[PLANTAS][PLAZAS];

        leerEstadoPlazas(aparcamiento, teclado);
        mostrarEstadoPlantas(aparcamiento);
        mostrarTotales(aparcamiento);
        mostrarPlantaConMasLibres(aparcamiento);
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

        static void mostrarEstadoPlantas(int[][] aparcamiento) {
        for (int planta = 0; planta < PLANTAS; planta++) {
            int libres = 0;
            System.out.print("Planta " + (planta + 1) + ": ");
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                System.out.print(aparcamiento[planta][plaza] + " ");
                if (aparcamiento[planta][plaza] == 0) {
                    libres++;
                }
            }
            System.out.println("-> plazas libres: " + libres);
        }
    }

        static void mostrarTotales(int[][] aparcamiento) {
        int libres = 0;
        int ocupadas = 0;
        for (int planta = 0; planta < PLANTAS; planta++) {
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                if (aparcamiento[planta][plaza] == 0) {
                    libres++;
                } else {
                    ocupadas++;
                }
            }
        }
        System.out.println("Total de plazas libres: " + libres);
        System.out.println("Total de plazas ocupadas: " + ocupadas);
 
    }
        static void mostrarPlantaConMasLibres(int[][] aparcamiento) {
        int plantaMejor = 0;
        int maxLibres = -1;
        for (int planta = 0; planta < PLANTAS; planta++) {
            int libres = 0;
            for (int plaza = 0; plaza < PLAZAS; plaza++) {
                if (aparcamiento[planta][plaza] == 0) {
                    libres++;
                }
            }
            if (libres > maxLibres) {
                maxLibres = libres;
                plantaMejor = planta;
            }
        }
        System.out.println("La planta con más plazas libres es la " + (plantaMejor + 1)
                + " (" + maxLibres + " libres)");
    }
}