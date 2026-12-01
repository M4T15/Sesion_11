interface Estrategia {
    double calcular(double precio);
}

class Normal implements Estrategia {
    public double calcular(double precio) { return precio; }
}

class Descuento20 implements Estrategia {
    public double calcular(double precio) { return precio * 0.8; }
}

class Producto {
    Estrategia est;
    void setEstrategia(Estrategia est) { this.est = est; }
    double pagar(double precio) { return est.calcular(precio); }
}

public class MainStrategy {
    public static void main(String[] args) {
        Producto p = new Producto();
        p.setEstrategia(new Normal());
        System.out.println("Normal: " + p.pagar(100));

        p.setEstrategia(new Descuento20());
        System.out.println("Promo: " + p.pagar(100));
    }
}