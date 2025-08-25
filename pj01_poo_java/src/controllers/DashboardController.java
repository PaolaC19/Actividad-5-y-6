//Define el paquete al que pertenece esta clase (controllers), usado para organizar el código.//
package controllers;
// Importa la clase DashboardView desde el paquete views.dashboard, porque el controlador lo necesita para funcionar.
import views.dashboard.DashboardView;
// Declara la clase pública DashboardController.
public class DashboardController {
    //Se declara un atributo privado de tipo DashboardView llamado ldashboardView. Esto establece la relación entre el controlador y la vista
    private DashboardView dashboardView;
    // Se define el constructor de la clase DashboardController. Este se ejecuta automáticamente al crear un objeto de esta clase.
    public DashboardController() {
        //Se crea un nuevo obejto de la vista DashboardView y se asigna a la vaiable dashboardView.Esto significa que al instanciar el controlador, se abrira automáticamente el menú del Dashboard.
        dashboardView = new DashboardView();
    //Cierre del constructor    
    }
// Cierre de la clase DashboardController.    
}
