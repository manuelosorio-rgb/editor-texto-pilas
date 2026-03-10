import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EditorTexto editor = new EditorTexto(100);

        int opcion;

        do {

            System.out.println("\n---- EDITOR DE TEXTO ----");
            System.out.println("1. Escribir texto");
            System.out.println("2. Deshacer");
            System.out.println("3. Rehacer");
            System.out.println("4. Mostrar texto actual");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Escriba el texto: ");
                    String texto = sc.nextLine();
                    editor.escribir(texto);
                    break;

                case 2:
                    editor.deshacer();
                    break;

                case 3:
                    editor.rehacer();
                    break;

                case 4:
                    editor.mostrarTexto();
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}