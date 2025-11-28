public class Triangulo extends Figura implements Dibujable {
    private double lado1, lado2, lado3;

    public Triangulo(double lado1, double lado2, double lado3) {
        setLados(lado1, lado2, lado3);
    }

    public void setLados(double lado1, double lado2, double lado3) {
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0)
            throw new IllegalArgumentException("Los lados deben de ser positivos");

        //Ver si es un triangulo real
        if (lado1 + lado2 <= lado3 ||
            lado1 + lado3 <= lado2 ||
            lado2 + lado3 <= lado1)
        throw new IllegalArgumentException("Los lados no forman un truangulo");

        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double calcularArea() {
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s*(s-lado1)*(s-lado2)*(s-lado3));
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    @Override
    public void dibujar() {
        System.out.println("   *   ");
        System.out.println("  ***  ");
        System.out.println(" ***** ");
        System.out.println("*******");

    }

    @Override
    public String toString() {
        return "Triangulo (lados = " + lado1 + "," + lado2 + "," + lado3 + ")";
    }
}
