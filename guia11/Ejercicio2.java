import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
}

// Strategy: cada descuento calcula el total de una lista de productos
interface Descuento {
    double calcularTotal(List<Producto> productos);
}

class SinDescuento implements Descuento {
    public double calcularTotal(List<Producto> productos) {
        double total = 0;
        for (Producto p : productos) total += p.getPrecio();
        return total;
    }
}

// 10% sobre el total
class DescuentoFijo implements Descuento {
    public double calcularTotal(List<Producto> productos) {
        return new SinDescuento().calcularTotal(productos) * 0.9;
    }
}

// 30% de descuento a los productos que aparecen 2 o más veces
class DescuentoPorcentual implements Descuento {
    public double calcularTotal(List<Producto> productos) {
        double total = 0;
        for (Producto p : productos) {
            int repetidos = 0;
            for (Producto otro : productos) {
                if (otro.getNombre().equals(p.getNombre())) repetidos++;
            }
            total += (repetidos >= 2) ? p.getPrecio() * 0.7 : p.getPrecio();
        }
        return total;
    }
}

// Con 3 o más productos, 50% de descuento al más barato
class DescuentoPorcentualAcumulado implements Descuento {
    public double calcularTotal(List<Producto> productos) {
        double total = new SinDescuento().calcularTotal(productos);
        if (productos.size() >= 3) {
            double menor = productos.get(0).getPrecio();
            for (Producto p : productos) {
                if (p.getPrecio() < menor) menor = p.getPrecio();
            }
            total -= menor * 0.5;
        }
        return total;
    }
}

// Contexto: usa la estrategia elegida
class CalculadoraDePrecios {
    private Descuento descuento = new SinDescuento();

    public void setDescuento(Descuento descuento) {
        this.descuento = descuento;
    }

    public double calcular(List<Producto> productos) {
        return descuento.calcularTotal(productos);
    }
}

public class Ejercicio2 {
    public static void main(String[] args) {
        List<Producto> carrito = new ArrayList<>();
        carrito.add(new Producto("Mouse", 50));
        carrito.add(new Producto("Mouse", 50));
        carrito.add(new Producto("Teclado", 120));
        carrito.add(new Producto("Monitor", 400));

        CalculadoraDePrecios calc = new CalculadoraDePrecios();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n1. Sin descuento");
            System.out.println("2. Descuento fijo (10%)");
            System.out.println("3. Descuento porcentual (2 iguales -> 30%)");
            System.out.println("4. Descuento acumulado (3+ productos -> 50% al más barato)");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            op = sc.nextInt();

            switch (op) {
                case 1: calc.setDescuento(new SinDescuento()); break;
                case 2: calc.setDescuento(new DescuentoFijo()); break;
                case 3: calc.setDescuento(new DescuentoPorcentual()); break;
                case 4: calc.setDescuento(new DescuentoPorcentualAcumulado()); break;
                default: continue;
            }
            System.out.println("Total a pagar: " + calc.calcular(carrito));
        } while (op != 0);
    }
}
