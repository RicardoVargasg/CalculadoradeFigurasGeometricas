public class Circulo extends Figura implements Dibujable {
    private double radio;

    public Circulo(double radio){
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        if (radio <= 0){
            throw new IllegalArgumentException("El radio tiene que ser un número positivo");
        }
        this.radio = radio;
    }




    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public void dibujar() {
        System.out.println("   ***   ");
        System.out.println(" *     * ");
        System.out.println("*       *");
        System.out.println(" *     * ");
        System.out.println("   ***   ");

    }

    @Override
    public String toString() {
        return "Círculo (radio = " + radio + ")";
    }
}
