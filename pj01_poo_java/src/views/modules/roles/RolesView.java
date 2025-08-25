//Declara el paquete al que pertenece esta clase. 
package views.modules.roles;
//Importa la clase Scanner del paquete java.util. Esta clase es esencial para leer la entrada del usuario desde la consola
import java.util.Scanner;
//Declara que la clase es pública
public class RolesView {
    //Declara una variable de instancia llamada menu de tipo int. Esta variable se usará para almacenar la opción que el usuario elija del menú. Al ser private, solo es accesible dentro de esta clase.
    private  int menu;
    // Declara e inicializa una instancia de la clase Scanner llamada sc. El objeto sc se usa para leer la entrada del usuario del flujo de entrada estándar (System.in), que es la consola. 
    private Scanner sc = new Scanner(System.in);
    //Define el constructor de la clase RolesView. El código dentro de este método se ejecuta automáticamente cuando se crea un nuevo objeto RolesView. 
    public RolesView(){
        // /Inicia un bucle do-while, lo que garantiza que el menú se muestre al menos una vez.
        do {
           //Estas líneas muestran en consola un menú de "Gestion de Roles", que como opciones tiene: 1.Registrar Rol, 2. Listar Roles, 3. Actualizar Rol, 4. Eliminar Rol, 0. Cerrar Sesión. 
           System.out.println("\n|------------------------------------------------------------------|");
           System.out.println("|----------------------------GESTIÓN DE ROLES ---------------------|");
           System.out.println("|------------------------------------------------------------------|");
           System.out.println("   1. Registrar Rol");
           System.out.println("   2. Listar Roles");
           System.out.println("   3. Actualizar Rol");
           System.out.println("   4. Eliminar Rol");
           System.out.println("   0. Cerrar Sesión");
           System.out.println("|------------------------------------------------------------------|");
           // Imprime un mensaje en la consola pidiendo al usuario que seleccione una opción. A diferencia de println, print no agrega una nueva línea al final, lo que permite que el cursor permanezca en la misma línea para la entrada del usuario
           System.out.print("|---- Seleccione una opción : ");
           //El programa lee el número ingresado por el usuario y lo guarda en la variable menu.
           menu = sc.nextInt();
           //Imprime una línea de separación para cerrar la sección de entrada del usuario, mejorando la legibilidad.
           System.out.println("|------------------------------------------------------------------|");
           // //Inicia una sentencia switch que evalúa el valor de la variable menu. Este tipo de estructura de control es ideal para manejar múltiples opciones basadas en un solo valor. 
           switch (menu) {
                //Este bloque se ejecuta si el valor de menu es 1. Imprime un encabezado "REGISTRAR ROL" y luego la palabra clave break; sale de la sentencia switch, evitando que el código de otros case se ejecute accidentalmente.
                case 1:
                    System.out.println("\n|------------------------------------------------------------------|");
                    System.out.println("|---------------------------- REGISTRAR ROL ------------------------|");
                    System.out.println("|------------------------------------------------------------------|");
                    break;
                //Similar al caso anterior, este bloque se ejecuta si menu es 2. Imprime el encabezado "LISTAR ROLES " y luego sale del switch.    
                case 2:
                    System.out.println("\n|------------------------------------------------------------------|");
                    System.out.println("|---------------------------- LISTAR ROLES ------------------------|");
                    System.out.println("|------------------------------------------------------------------|");
                    break;
                // Similar al caso anterior, este bloque se ejecuta si menu es 3. Imprime el encabezado "ACTUALIZAR ROL" y luego sale del switch.   
                case 3:
                    System.out.println("\n|------------------------------------------------------------------|");
                    System.out.println("|---------------------------- ACTUALIZAR ROL ------------------------|"); 
                    System.out.println("|------------------------------------------------------------------|");
                    break;
                // // Similar al caso anterior, este bloque se ejecuta si menu es 4. Imprime el encabezado "ELIMINAR ROL" y luego sale del switch.   
                case 4:
                    System.out.println("\n|------------------------------------------------------------------|");
                    System.out.println("|---------------------------- ELIMINAR ROL ------------------------|");
                    System.out.println("|------------------------------------------------------------------|");
                    break;
                // Si el usuario escoge 0, este bloque se ejecuta. Imprime un mensaje de "¡Sesión Cerrada!" para indicar que la sesión ha terminado.
                case 0:
                    System.out.println("|---- ¡Sesión Cerrada!...");
                    System.out.println("|------------------------------------------------------------------|");
                    break;
                //Este es el caso por defecto. Se ejecuta si el valor de menu no coincide con ninguno de los casos anteriores (1, 2, 3, 4, 0). Imprime un mensaje de "¡Opción No Válida!" para informar al usuario de su error.   
                default:
                    System.out.println("|---- ¡Opción No valida!");
                    System.out.println("|------------------------------------------------------------------|");
               
              
           }
        //Esta es la condición del bucle do-while. El bucle continuará ejecutándose (es decir, el menú se volverá a mostrar) mientras el valor de menu no sea igual a 0. Una vez que el usuario ingrese 0, la condición será falsa y el bucle terminará, finalizando la ejecución del programa.           
        } while (menu != 0);
    //Cierre del Constructor    
    }
// Cierre de la clase RolesView    
}
