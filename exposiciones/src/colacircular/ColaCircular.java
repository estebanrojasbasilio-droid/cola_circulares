/*Esteban Antonio Rojas Basilio
Daniela Castrillon
*/
package colacircular; 

public class ColaCircular { 
    
    Nodo frente; 
    // Guarda la referencia al primer nodo de la cola.

    Nodo fin; 
    // Guarda la referencia al último nodo de la cola.

    // Insertar
    public void insertar(int dato) { 
        // Método público que permite insertar un dato en la cola.

        Nodo nuevo = new Nodo(dato); 
        // Crea un nuevo nodo con el dato recibido por parámetro.

        // Si la cola está vacía
        if (frente == null) { 
            // Verifica si no hay elementos en la cola.

            frente = nuevo; 
            // El nuevo nodo pasa a ser el primero.

            fin = nuevo; 
            // El nuevo nodo también pasa a ser el último.

            fin.siguiente = frente; 
            // El último nodo apunta al primero para formar la cola circular.
        } else { 
            // Si la cola ya tiene elementos...

            fin.siguiente = nuevo; 
            // El último nodo actual apunta al nuevo nodo.

            fin = nuevo; 
            // El nuevo nodo pasa a ser el último de la cola.

            fin.siguiente = frente; 
            // Se vuelve a conectar el último con el primero para mantener la circularidad.
        }

        System.out.println("Dato insertado: " + dato); 
        // Muestra en pantalla el dato que se insertó.
    }

    // Eliminar
    public void eliminar() { 
        // Método público que elimina el dato del frente de la cola.

        if (frente == null) { 
            // Verifica si la cola está vacía.

            System.out.println("La cola está vacía"); 
            // Muestra un mensaje si no hay datos para eliminar.

            return; 
            // Sale del método porque no hay nada que borrar.
        }

        System.out.println("Dato eliminado: " + frente.dato); 
        // Muestra el dato que se va a eliminar.

        // Si solo hay un elemento
        if (frente == fin) { 
            // Comprueba si solo existe un nodo en la cola.

            frente = null; 
            // La cola queda vacía.

            fin = null; 
            // El final también queda vacío.
        } else { 
            // Si hay más de un nodo...

            frente = frente.siguiente; 
            // El frente avanza al siguiente nodo.

            fin.siguiente = frente; 
            // El último nodo vuelve a apuntar al nuevo frente.
        }
    }

    // Mostrar
    public void mostrar() { 
        // Método público que muestra todos los elementos de la cola.

        if (frente == null) { 
            // Verifica si la cola está vacía.

            System.out.println("La cola está vacía"); 
            // Muestra el mensaje si no hay elementos.

            return; 
            // Termina el método.
        }

        Nodo aux = frente; 
        // Crea una variable auxiliar para recorrer la cola desde el frente.

        System.out.println("Elementos de la cola circular:"); 
        // Muestra un título antes de imprimir los datos.

        do { 
            // Empieza un recorrido que se ejecuta al menos una vez.

            System.out.print(aux.dato + " "); 
            // Imprime el dato del nodo actual.

            aux = aux.siguiente; 
            // Avanza al siguiente nodo.
        } while (aux != frente); 
        // Repite hasta volver al nodo inicial.

        System.out.println(); 
        // Imprime un salto de línea al final.
    }
}