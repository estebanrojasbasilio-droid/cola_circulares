package colacircular;

import java.util.Scanner;

public class Main {
    // Define la clase principal del programa.

    public static void main(String[] args) {
        // Método principal: aquí empieza la ejecución del programa.

        Scanner sc = new Scanner(System.in);
        // Crea un objeto Scanner para leer datos por teclado.

        ColaCircular cola = new ColaCircular();
        // Crea un objeto de la clase ColaCircular para usar la cola.

        int opcion;
        // Variable para guardar la opción elegida por el usuario.

        int dato;
        // Variable para guardar el número que se va a insertar.

        do {
            // Inicia un ciclo que se repetirá hasta que el usuario elija salir.

            System.out.println("\n--- MENU COLA CIRCULAR ---");
            // Muestra el título del menú.

            System.out.println("1. Insertar");
            // Muestra la opción para insertar un dato.

            System.out.println("2. Eliminar");
            // Muestra la opción para eliminar un dato.

            System.out.println("3. Mostrar");
            // Muestra la opción para mostrar los datos de la cola.

            System.out.println("4. Salir");
            // Muestra la opción para salir del programa.

            System.out.print("Digite una opción: ");
            // Pide al usuario que ingrese una opción por teclado.

            opcion = sc.nextInt();
            // Lee la opción digitada por el usuario.

            switch (opcion) {
                // Evalúa la opción seleccionada.

                case 1:
                    // Si el usuario elige insertar...

                    System.out.print("Digite un número: ");
                    // Pide el número que se va a guardar en la cola.

                    dato = sc.nextInt();
                    // Lee el número ingresado por teclado.

                    cola.insertar(dato);
                    // Llama al método insertar para agregar el dato a la cola.

                    break;
                    // Termina este caso.

                case 2:
                    // Si el usuario elige eliminar...

                    cola.eliminar();
                    // Llama al método eliminar para borrar el frente de la cola.

                    break;
                    // Termina este caso.

                case 3:
                    // Si el usuario elige mostrar...

                    cola.mostrar();
                    // Llama al método mostrar para imprimir los elementos.

                    break;
                    // Termina este caso.

                case 4:
                    // Si el usuario elige salir...

                    System.out.println("Programa finalizado");
                    // Muestra un mensaje de salida.

                    break;
                    // Termina este caso.

                default:
                    // Si la opción no es válida...

                    System.out.println("Opción incorrecta");
                    // Muestra un mensaje de error.
            }

        } while (opcion != 4);
        // Repite el menú hasta que la opción sea 4.

    }
}
