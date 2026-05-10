package Figuras;

public class TrianguloRectangulo extends Figura {

    private double catetoa;
    private double catetob;

    public TrianguloRectangulo(String color, boolean rellena, double catetoa, double catetob) {
        super(color, rellena);
        this.catetoa = catetoa;
        this.catetob = catetob;
    }

    @Override
    public double calcularArea() {
        return (catetoa * catetob) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return catetoa + catetob + Math.sqrt(catetoa * catetoa + catetob * catetob);
    }
}
