import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

       
        System.out.print("Nombre del cliente: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la cantidad de entradas: ");
        int entradas = teclado.nextInt();

        System.out.print("Ingrese el precio de cada entrada: ");
        double precio = teclado.nextDouble();

        
        double subtotal = calcularSubtotal(entradas, precio);
        double descuento = calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = calcularPuntos(total);
        System.out.println(); 
        mostrarTitulo();
        mostrarTicket(nombre, subtotal, descuento, total, puntos);
        
        teclado.close();
    }

    public static void mostrarTitulo() {
        System.out.println("=====================================");
        System.out.println("      CINE DE LA ESPE - TICKET       ");
        System.out.println("=====================================");
    }

   
    public static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    
    public static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    
    public static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        } else {
            return 0.0;
        }
    }

    
    public static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    
    public static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        System.out.println("Cliente:   " + nombre);
        System.out.printf("Subtotal:  $%.2f%n", subtotal);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total:     $%.2f%n", total);
        System.out.println("Puntos:    " + puntos);
        System.out.println("===============================");
    }
}