package colacircular;
// Indica que esta clase pertenece al paquete colacircular.

public class Nodo {
// Define la clase Nodo.

    int dato;
// Guarda el valor que tendrá el nodo.

    Nodo siguiente;
// Guarda la referencia al siguiente nodo.

    // Constructor
    public Nodo(int dato) {
    // Constructor de la clase Nodo, se usa para crear e inicializar un nodo.

        this.dato = dato;
        // Asigna al atributo dato el valor recibido por parámetro.

        this.siguiente = null;
        // Inicializa siguiente en null porque todavía no apunta a otro nodo.
    }
}