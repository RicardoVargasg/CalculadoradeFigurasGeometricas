public class Rectangulo extends Figura implements Dibujable {
    private double base;
    private double altura;

    public Rectangulo(double altura, double base) {
        setBase(base);
        setAltura(altura);
    }

    public double getBase() { return base; }
    public double getAltura() { return altura; }

    public void setBase(double base) {
        if (base <= 0)
            throw new IllegalArgumentException("La base tiene que estar en positivo");
        this.base = base;
    }

    public void setAltura(double altura) {
        if (altura <= 0)
            throw new IllegalArgumentException("La altura debe de estar en positivo");
        this.altura = altura;
    }


    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    @Override
    public void dibujar() {
        System.out.println("*************");
        System.out.println("*           *");
        System.out.println("*           *");
        System.out.println("*************");

    }

    @Override
    public String toString() {
        return "Rectangulo (base=" + base + ", altura = " + altura + ")";
    }
}
