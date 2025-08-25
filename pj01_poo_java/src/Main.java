// Esta línea importa la clase RouterControllers desde el paquete routes
import routes.RouterControllers;
// Declaración de la clase pública Main. Esta clase será el punto de entrada del programa.
public class Main {
    // Método main, el que Java ejecuta primero al iniciar el programa. String[] args permite recibir argumentos desde la consola.
    public static void main(String[] args) {
        // Esta es la línea más importante del código. Aquí se crea una nueva instancia de la clase RouterControllers y se asigna a una variable llamada router. Al crear este objeto, se inicializa el flujo de la aplicación. Es muy probable que el constructor de RouterControllers se encargue de llamar a los controladores y vistas necesarios para que la aplicación comience a funcionar
        RouterControllers router = new RouterControllers();
    // Cierre del metodo    
    }
 //Cierre de la clase   
}
