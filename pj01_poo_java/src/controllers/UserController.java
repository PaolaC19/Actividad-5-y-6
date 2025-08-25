//Define el paquete al que pertenece esta clase (controllers), usado para organizar el código.
package controllers;
//Importa la clase CuestomersView desde su paquete correspondiente (views.modules,users.cuestomers). Esto es necesario porque el controlador trabajara directamente con esa vista
import views.modules.users.cuestomers.CuestomersView;
// Declara la clase pública UserController
public class UserController {
    //Se declara un atributo privado de tipo CuestomersView llamado cuestomersView. Esto establece la relación entre el controlador y la vista.
    private CuestomersView cuestomersView;
    //Se define el constructor de la clase UserController. Este se ejecuta automáticamente al crear un objeto de esta clase.
    public UserController(){
        //Dentro del constructor, esta línea crea una nueva instancia de la clase UsersView y la asigna a la variable userView. Al crearse un objeto UsersView, su constructor se ejecuta, lo que, según el código que proporcionaste antes, inicia el bucle do-while y muestra el menú en la consola. En esencia, esta es la línea que "lanza" la interfaz de usuario
        cuestomersView = new CuestomersView();
    //Cierre del constructor    
    }
// Cierre de la clase UserController    
}
