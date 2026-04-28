import java.util.Scanner;

public class CasoAsesino {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String user;
        int p = 0;
        int op;
        int edad;
        boolean listo = false;

        System.out.println("Zona del detective");
        System.out.print("Como te llamas ? ");
        user = sc.nextLine();

        System.out.print("Que edad tienes? ");
        edad = sc.nextInt();
        sc.nextLine();

        if (edad < 18) {
            System.out.println("\nLo siento " + user + ", eres menor de edad. No puedes continuar.");
        } else {
            System.out.println("\nHola " + user + ", tienes que encontrar 3 pistas.");

            do {
                System.out.println("\nMenu");
                System.out.println("1. Buscar pistas");
                System.out.println("2. Ver sospechosos");
                System.out.println("3. Cerrar el caso");
                System.out.print("Elige(1 a 3): ");

                op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1:
                        System.out.println("\nBuscando cosas…");
                        String[] lista = {
                            "Huella digital en la ventana",
                            "Copa de vino con residuos",
                            "Nota rasgada en el escritorio",
                            "Cuchillo en la cocina"
                        };
                        p = 0;
                        for (int i = 0; i < lista.length; i++) {
                            p++;
                            System.out.println("Pista numero " + p + ": " + lista[i]);
                        }
                        System.out.println("Pistas totales: " + p);
                        break;
                    case 2:
                        System.out.println("\nInterrogatorio");
                        String[] gente = {"James Barnes", "Aurelio Vásquez", "Victoria Reyes", "Bruno Quiroga"};
                        int j = 0;
                        String mas = "si";

                        while (mas.equalsIgnoreCase("si") && j < gente.length) {
                            System.out.println("Hablando con: " + gente[j]);
                            System.out.println("Dice que no hizo nada");
                            j++;

                            if (j < gente.length) {
                                System.out.print("¿Seguir con el otro? (si / no): ");
                                mas = sc.nextLine();
                            } else {
                                System.out.println("No hay nadie mas.");
                                mas = "no";
                            }
                        }
                        break;
                    case 3:
                        if (p >= 3) {
                            System.out.println("\nYa lo tienes");
                            System.out.println("El culpable es Aurelio Vásquez.");
                            System.out.println("Bien hecho " + user + ".");
                            listo = true;
                        } else if (p > 0) {
                            System.out.println("\nSolo tienes " + p + " pistas, te faltan.");
                        } else {
                            System.out.println("\nNo tienes nada todavia.");
                        }
                        break;
                    default:
                        System.out.println("Esa opcion no vale.");
                        break;
                }
            } while (!listo);
        }

        System.out.println("\nAdios " + user + ". Caso terminado.");
    }
}
