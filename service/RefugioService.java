package refugio.service;

import refugio.model.*;
import refugio.interfaces.Adoptable;
import refugio.interfaces.Entrenable;
import refugio.util.InputUtil;

import java.util.ArrayList;
import java.util.List;

public class RefugioService {
    private List<Cliente> clientes = new ArrayList<>();

    public RefugioService() {
        // Datos iniciales de prueba para comprobar el polimorfismo rápido
        Cliente c1 = new Cliente("Carlos Muñoz");
        c1.agregarMascota(new Perro("Rambo", 4));
        c1.agregarMascota(new Gato("Michi", 2));
        clientes.add(c1);
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== 🐾 REFUGIO ANIMAL - SISTEMA DE GESTIÓN ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar y asignar mascota");
            System.out.println("3) Ver clientes y mascotas (Polimorfismo)");
            System.out.println("4) Entrenar perros (Interfaces)");
            System.out.println("0) Salir");
            System.out.print("👉 Seleccione una opción: ");

            int op = InputUtil.leerInt();
            switch (op) {
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 4 -> entrenarMascotas();
                case 0 -> {
                    System.out.println("👋 Saliendo del sistema de refugio.");
                    salir = true;
                }
                default -> System.out.println("⚠️ Opción inválida.");
            }
        }
    }

    private void crearCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = InputUtil.leerTexto();
        if (nombre.isEmpty()) {
            System.out.println("⚠️ El nombre no puede estar vacío.");
            return;
        }
        clientes.add(new Cliente(nombre));
        System.out.println("✅ Cliente registrado con éxito.");
    }

    private void registrarMascota() {
        if (clientes.isEmpty()) {
            System.out.println("⚠️ No hay clientes registrados. Primero cree uno.");
            return;
        }

        System.out.println("\n--- Seleccione el Cliente ---");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + clientes.get(i).getNombre());
        }
        System.out.print("👉 Número de cliente: ");
        int idx = InputUtil.leerInt() - 1;

        if (idx < 0 || idx >= clientes.size()) {
            System.out.println("❌ Cliente inválido.");
            return;
        }
        Cliente clienteSeleccionado = clientes.get(idx);

        System.out.println("\nTipo de mascota:");
        System.out.println("1) Perro 🐶");
        System.out.println("2) Gato 🐱");
        System.out.print("👉 Selección: ");
        int tipo = InputUtil.leerInt();

        if (tipo != 1 && tipo != 2) {
            System.out.println("❌ Tipo de mascota inválido.");
            return;
        }

        System.out.print("Nombre de la mascota: ");
        String name = InputUtil.leerTexto();
        System.out.print("Edad de la mascota: ");
        int edad = InputUtil.leerInt();

        if (edad < 0) {
            System.out.println("❌ La edad no puede ser negativa.");
            return;
        }

        if (tipo == 1) {
            clienteSeleccionado.agregarMascota(new Perro(name, edad));
        } else {
            clienteSeleccionado.agregarMascota(new Gato(name, edad));
        }
        System.out.println("✅ Mascota asignada correctamente.");
    }

    private void mostrarDatos() {
        if (clientes.isEmpty()) {
            System.out.println("📭 El refugio no tiene clientes registrados.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("📋 REPORTE COMPLETO DEL REFUGIO");
        System.out.println("========================================");
        for (Cliente c : clientes) {
            System.out.println("\n👤 Cliente: " + c.getNombre());
            List<Mascota> lista = c.getMascotas();
            if (lista.isEmpty()) {
                System.out.println("   (No tiene mascotas registradas)");
            } else {
                for (Mascota m : lista) {
                    System.out.print("   - ");
                    m.mostrarInfo();
                    m.hacerSonido(); // Polimorfismo en acción
                    if (m instanceof Adoptable) {
                        System.out.println("     📜 Ficha: " + ((Adoptable) m).datosAdopcion());
                    }
                }
            }
        }
    }

    private void entrenarMascotas() {
        System.out.println("\n--- Iniciando sesión de entrenamiento ---");
        boolean huboEntrenamiento = false;
        for (Cliente c : clientes) {
            for (Mascota m : c.getMascotas()) {
                if (m instanceof Entrenable) {
                    ((Entrenable) m).entrenar(); // Usa la interfaz
                    huboEntrenamiento = true;
                }
            }
        }
        if (!huboEntrenamiento) {
            System.out.println("📭 No hay mascotas entrenables asignadas en este momento.");
        }
    }
}
