import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class EjercicioMenuDeOpcionesIterativo {
    public static void main(String[] args) {

        // Variable que guardará la opción elegida por el usuario
        int opcionIndice = 0;

        // Mapa que asocia el nombre de la opción con un número
        Map<String, Integer> opciones = new HashMap<>();
        opciones.put("Actualizar", 1);
        opciones.put("Eliminar", 2);
        opciones.put("Agregar", 3);
        opciones.put("Listar", 4);
        opciones.put("Salir", 5);

        // Convertimos las claves del mapa en un arreglo de objetos
        // para poder mostrarlas en el JOptionPane
        Object[] opArreglo = opciones.keySet().toArray();

        // Bucle do-while para que el menú se repita hasta que el usuario elija "Salir"
        do
        {

            // Mostramos el menú con JOptionPane
            Object opcion = JOptionPane.showInputDialog(null,
                    "Seleccione un Opción",
                    "Mantenedor de Productos",
                    JOptionPane.INFORMATION_MESSAGE, null, opArreglo, opArreglo[0]);

            // Si el usuario no selecciona nada
            if (opcion == null) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar una operación");
            } else {
                // Obtenemos el número asociado a la opción elegida
                opcionIndice = opciones.get(opcion.toString());
            }

            // Ejecutamos la acción según la opción seleccionada
            switch (opcionIndice) {
                case 1:
                    JOptionPane.showMessageDialog(null, "Producto actualizado correctamente");
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "Listado de productos");
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Haz salido con éxito!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }

            // El menú se repite mientras la opción NO sea salir
        } while (opcionIndice != 5);
    }

}