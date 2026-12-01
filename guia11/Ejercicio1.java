import java.util.ArrayList;
import java.util.List;

// Observador: quien recibe las notificaciones
interface Observador {
    void actualizar(Notificacion n);
}

class Notificacion {
    private String tipo;
    private String mensaje;

    public Notificacion(String tipo, String mensaje) {
        this.tipo = tipo;
        this.mensaje = mensaje;
    }

    public String getTipo() { return tipo; }
    public String getMensaje() { return mensaje; }
}

class Usuario implements Observador {
    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(Notificacion n) {
        System.out.println(nombre + " recibió [" + n.getTipo() + "]: " + n.getMensaje());
    }
}

// Sujeto: mantiene la lista de usuarios suscritos
class Tienda {
    private List<Observador> suscritos = new ArrayList<>();

    public void suscribir(Observador o) {
        suscritos.add(o);
    }

    public void desuscribir(Observador o) {
        suscritos.remove(o);
    }

    public void publicar(Notificacion n) {
        for (Observador o : suscritos) {
            o.actualizar(n);
        }
    }
}

public class Ejercicio1 {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");

        tienda.suscribir(ana);
        tienda.suscribir(luis);
        tienda.publicar(new Notificacion("Promoción", "2x1 en laptops"));

        System.out.println("--- Luis se desuscribe ---");
        tienda.desuscribir(luis);
        tienda.publicar(new Notificacion("Actualización", "Nuevo modelo disponible"));
    }
}
