// Declara el paquete al que pertenece esta clase.
package routes;
// Importa la clase Scanner del paquete java.util. Esta clase es esencial para leer la entrada del usuario desde la consola.
import controllers.RolesController;
//Declara que la clase es pública
public class RouterControllers {
    //Se declara un atributo privado de tipo RolesController llamado rolesController. Esto establece la relación entre el controlador y la vista.
    private RolesController rolesController;
    //Se define el constructor de la clase RouterController. Este se ejecuta automáticamente al crear un objeto de esta clase.
    public RouterControllers() {
        //Dentro del constructor, esta línea crea una nueva instancia de la clase RolesController y la asigna a la variable rolesController. Al crearse un objeto RolesController, su constructor se ejecuta, lo que, según el código que proporcionaste antes, inicia el bucle do-while y muestra el menú en la consola. En esencia, esta es la línea que "lanza" la interfaz de usuario
        rolesController = new RolesController();
    // Cierre del constructor   
    }
// Cierre de la clase RouterControllers    
}
