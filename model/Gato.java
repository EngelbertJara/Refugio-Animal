package refugio.model;

import refugio.interfaces.Adoptable;

public class Gato extends Mascota implements Adoptable {

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(" 🐱 dice: ¡Miau, Miau!");
    }

    @Override
    public String datosAdopcion() {
        return "Refugio informa: Gato " + nombre + " disponible para adopción.";
    }
}