// Define el paquete al que pertenece esta clase (controllers), usado para organizar el código.
package controllers;
// Importa la clase LandingView desde su paquete correspondiente (views.landing). Esto es necesario para que LandingController pueda crear y utilizar un objeto de tipo LandingView.
import views.landing.LandingView;
// Declara la clase pública LandingController.
public class LandingController {
    //  Se declara un atributo privado de tipo LandingView llamado landingView. Esto establece la relación entre el controlador y la vista.
    private LandingView landingView;
    // Se define el constructor de la clase LandingController. Este se ejecuta automáticamente al crear un objeto de esta clase.
    public LandingController (){
        // Dentro del constructor, esta línea crea una nueva instancia de la clase LandingView y la asigna a la variable landingView. Al crearse un objeto LandingView, su constructor se ejecuta, lo que, según el código que proporcionaste antes, inicia el bucle do-while y muestra el menú en la consola. En esencia, esta es la línea que "lanza" la interfaz de usuario.
        landingView = new LandingView();
    // Cierre del constructor.   
    }
// Cierre de la clase LandingController.    
}
