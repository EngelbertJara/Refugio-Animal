package refugio.app;

import refugio.service.RefugioService;

public class Main {
    public static void main(String[] args) {
        RefugioService servicio = new RefugioService();
        servicio.iniciar();
    }
}
