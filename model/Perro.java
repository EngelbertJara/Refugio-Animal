package refugio.model;

import refugio.interfaces.Adoptable;
import refugio.interfaces.Entrenable;

public class Perro extends Mascota implements Adoptable, Entrenable {

    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(" 🐶 dice: ¡Guau, Guau!");
    }

    @Override
    public String datosAdopcion() {
        return "Refugio informa: Perro " + nombre + " está listo para adopción.";
    }

    @Override
    public void entrenar() {
        System.out.println("✨ " + nombre + " ha sido entrenado y respondió a las órdenes 🐾");
    }
}
