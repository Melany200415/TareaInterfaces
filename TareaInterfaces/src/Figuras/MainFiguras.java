package Figuras;
public class MainFiguras {

    public static void main(String[] args) {
//Figura[] es un  arreglo y todos los objetos se van a guardar en el  y se llama a describir con describir()
        Figura[] figuras = {
                new Circulo("Rojo", true, 5),
                new Circulo("Azul", false, 3),
                new Rectangulo("Verde", true, 4, 6),
                new Rectangulo("Amarillo", false, 2, 8),
                new TrianguloRectangulo("Morado", true, 3, 4),
                new TrianguloRectangulo("Gris", false, 6, 8)
        };
//For es para recorrer todos los objejtos de una vez para no llamar uno por uno
        for (Figura f : figuras) {//f :figuras el objetivo es f y compra si es circulo,etc.

            f.describir();
        }
    }
}

