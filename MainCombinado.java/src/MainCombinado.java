import java.util.*;

interface IEstrategia { double calc(double p); }
class PromoMitad implements IEstrategia { public double calc(double p) { return p * 0.5; } }

interface IObservador { void avisar(String m); }
class Cliente implements IObservador {
    String nom;
    Cliente(String nom) { this.nom = nom; }
    public void avisar(String m) { System.out.println(nom + " notificado: " + m); }
}

interface IComando { void ejecutar(); }

class Tienda implements IComando {
    List<IObservador> clientes = new ArrayList<>();
    IEstrategia est;
    double precio;

    Tienda(IEstrategia est, double precio) {
        this.est = est;
        this.precio = precio;
    }

    void suscribir(IObservador c) { clientes.add(c); }

    public void ejecutar() {
        double total = est.calc(precio);
        for (IObservador c : clientes) c.avisar("Compra por S/" + total);
    }
}

public class MainCombinado {
    public static void main(String[] args) {
        Tienda t = new Tienda(new PromoMitad(), 100);
        t.suscribir(new Cliente("Luis"));
        t.suscribir(new Cliente("Ana"));
        t.ejecutar();
    }
}