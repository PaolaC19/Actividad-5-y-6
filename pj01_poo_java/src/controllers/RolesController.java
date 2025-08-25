//Define el paquete al que pertenece esta clase (controllers), usado para organizar el código.
package controllers;
//Importa la clase RolesView desde su paquete correspondiente (views.modules.roles). Esto es necesario porque el controlador trabajara directamente con esa vista
import views.modules.roles.RolesView;
//Declara la clase pública RolesController
public class RolesController {
    // Se declara un atributo privado de tipo RolesView llamado rolesView. Esto establece la relación entre el controlador y la vista.
    private RolesView rolesView;
    //Se define el constructor de la clase RolesController. Este se ejecuta automáticamente al crear un objeto de esta clase.
    public RolesController() {
        //Dentro del constructor, esta línea crea una nueva instancia de la clase RolesView y la asigna a la variable rolesView. Al crearse un objeto RolesView, su constructor se ejecuta, lo que, según el código que proporcionaste antes, inicia el bucle do-while y muestra el menú en la consola. En esencia, esta es la línea que "lanza" la interfaz de usuario
        rolesView = new RolesView();
    //Cierre del Constructor    
    }
// Cierre de la clase RolesController    
}
