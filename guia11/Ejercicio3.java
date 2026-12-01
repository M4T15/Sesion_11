import java.util.Scanner;
import java.util.Stack;

interface Dispositivo {
    void encender();
    void apagar();
}

class Luz implements Dispositivo {
    public void encender() { System.out.println("Luz encendida"); }
    public void apagar() { System.out.println("Luz apagada"); }
}

class Ventilador implements Dispositivo {
    public void encender() { System.out.println("Ventilador encendido"); }
    public void apagar() { System.out.println("Ventilador apagado"); }
}

class AireAcondicionado implements Dispositivo {
    public void encender() { System.out.println("Aire acondicionado encendido"); }
    public void apagar() { System.out.println("Aire acondicionado apagado"); }
}

// Command: ejecutar y deshacer
interface Comando {
    void ejecutar();
    void deshacer();
}

class ComandoEncender implements Comando {
    private Dispositivo dispositivo;

    public ComandoEncender(Dispositivo d) { this.dispositivo = d; }

    public void ejecutar() { dispositivo.encender(); }
    public void deshacer() { dispositivo.apagar(); }
}

class ComandoApagar implements Comando {
    private Dispositivo dispositivo;

    public ComandoApagar(Dispositivo d) { this.dispositivo = d; }

    public void ejecutar() { dispositivo.apagar(); }
    public void deshacer() { dispositivo.encender(); }
}

// Invoker: ejecuta comandos y guarda el historial para deshacer
class ControlRemoto {
    private Stack<Comando> historial = new Stack<>();

    public void ejecutar(Comando c) {
        c.ejecutar();
        historial.push(c);
    }

    public void deshacer() {
        if (historial.isEmpty()) {
            System.out.println("No hay nada que deshacer");
        } else {
            System.out.print("Deshaciendo: ");
            historial.pop().deshacer();
        }
    }
}

public class Ejercicio3 {
    public static void main(String[] args) {
        Dispositivo[] dispositivos = { new Luz(), new Ventilador(), new AireAcondicionado() };
        ControlRemoto control = new ControlRemoto();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n1. Luz  2. Ventilador  3. Aire acondicionado");
            System.out.println("4. Deshacer última acción  0. Salir");
            System.out.print("Elige: ");
            op = sc.nextInt();

            if (op >= 1 && op <= 3) {
                System.out.print("1. Encender  2. Apagar: ");
                int accion = sc.nextInt();
                Dispositivo d = dispositivos[op - 1];
                if (accion == 1) control.ejecutar(new ComandoEncender(d));
                else control.ejecutar(new ComandoApagar(d));
            } else if (op == 4) {
                control.deshacer();
            }
        } while (op != 0);
    }
}
