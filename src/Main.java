import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Figura[] figuras = new Figura[50];
        int contador = 0;

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENU DE FIGURAS ===");
            System.out.println("1. Crear Circulo");
            System.out.println("2. Crear Rectangulo");
            System.out.println("3. Crear Triangulo");
            System.out.println("4. Mostrar resumen de figuras");
            System.out.println("5. Salir");
            System.out.println("Elige una opcion: ");

            int opcion;

            try {
                opcion = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada no valida, pon un numero.");
                scanner.nextLine();
                continue;
            }

            try{
                switch (opcion) {
                    case 1:
                        System.out.println("Pon el radio: ");
                        double radio = scanner.nextDouble();

                        Figura c = new Circulo(radio);
                        figuras[contador++] = c;

                        System.out.printf("Área: %.2f\n", c.calcularArea());
                        System.out.printf("Perímetro; %.2f\n", c.calcularPerimetro());
                        ((Dibujable) c).dibujar();
                        break;

                    case 2:
                        System.out.println("Pon la base: ");
                        double base = scanner.nextDouble();
                        System.out.println("Pon la altura: ");
                        double altura = scanner.nextDouble();

                        Figura r = new Rectangulo(base, altura);
                        figuras[contador++] = r;

                        System.out.printf("Área: %.2f\n", r.calcularArea());
                        System.out.printf("Perímetro; %.2f\n", r.calcularPerimetro());
                        ((Dibujable) r).dibujar();
                        break;

                    case 3:
                        System.out.println("Lado 1: ");
                        double l1 = scanner.nextDouble();
                        System.out.println("Lado 2: ");
                        double l2 = scanner.nextDouble();
                        System.out.println("Lado 2: ");
                        double l3 = scanner.nextDouble();

                        Figura t = new Triangulo(l1, l2, l3);
                        figuras[contador++] = t;

                        System.out.printf("Área: %.2f\n", t.calcularArea());
                        System.out.printf("Perímetro; %.2f\n", t.calcularPerimetro());
                        ((Dibujable) t).dibujar();

                    case 4:
                        System.out.printf("\n Resumen de figuras creadas: ");
                        for (int i = 0; i < contador; i++) {
                            System.out.println((i + 1) + ". " + figuras[i]);
                        }
                        break;

                    case 5:
                        salir = true;
                        break;

                    default:
                        System.out.println("Opcion invalida");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Error, pon un numero valido");
                scanner.nextLine();
            }
        }

        scanner.close();
        System.out.println("\n Programa terminado");
    }
}