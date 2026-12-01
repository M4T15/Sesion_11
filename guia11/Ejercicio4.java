// Patrones usados: Factory Method (crear bebidas) y Decorator (agregar extras)
// Temática: cafetería

interface Bebida {
    String descripcion();
    double precio();
}

class Cafe implements Bebida {
    public String descripcion() { return "Café"; }
    public double precio() { return 5.0; }
}

class Te implements Bebida {
    public String descripcion() { return "Té"; }
    public double precio() { return 3.0; }
}

// Factory: decide qué bebida crear según el tipo
class BebidaFactory {
    public static Bebida crear(String tipo) {
        if (tipo.equals("cafe")) return new Cafe();
        if (tipo.equals("te")) return new Te();
        throw new IllegalArgumentException("Bebida desconocida");
    }
}

// Decorator base: envuelve una bebida y le agrega algo
abstract class ExtraDecorator implements Bebida {
    protected Bebida bebida;

    public ExtraDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}

class ConLeche extends ExtraDecorator {
    public ConLeche(Bebida b) { super(b); }

    public String descripcion() { return bebida.descripcion() + " + leche"; }
    public double precio() { return bebida.precio() + 1.5; }
}

class ConAzucar extends ExtraDecorator {
    public ConAzucar(Bebida b) { super(b); }

    public String descripcion() { return bebida.descripcion() + " + azúcar"; }
    public double precio() { return bebida.precio() + 0.5; }
}

public class Ejercicio4 {
    public static void main(String[] args) {
        Bebida b1 = BebidaFactory.crear("cafe");
        b1 = new ConLeche(b1);
        b1 = new ConAzucar(b1);
        System.out.println(b1.descripcion() + " = S/ " + b1.precio());

        Bebida b2 = new ConAzucar(BebidaFactory.crear("te"));
        System.out.println(b2.descripcion() + " = S/ " + b2.precio());
    }
}
