import java.util.*;

interface Observador {
    void avisar(String msg);
}

class Usuario implements Observador {
    String nombre;
    Usuario(String nombre) { this.nombre = nombre; }
    public void avisar(String msg) { System.out.println(nombre + ": " + msg); }
}

class Notificador {
    List<Observador> lista = new ArrayList<>();
    void agregar(Observador u) { lista.add(u); }
    void enviar(String msg) {
        for (Observador u : lista) u.avisar(msg);
    }
}

public class MainObserver {
    public static void main(String[] args) {
        Notificador n = new Notificador();
        n.agregar(new Usuario("Luis"));
        n.agregar(new Usuario("Ana"));
        n.enviar("Nueva oferta disponible");
    }
}