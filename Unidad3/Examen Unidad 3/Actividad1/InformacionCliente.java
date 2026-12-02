public class InformacionCliente {
    public static void main(String[] args) {
        Cliente1 cliente1 = new Cliente1("Pulpi", "Perez", "Javier");
        Vehiculo vehiculo1 = new Vehiculo(3, "peugot", 1231434, cliente1, null, null);
        Siniestro siniestro1 = new Siniestro(0, null, null, null);
        cliente1.ImprimeCliente();
        vehiculo1.ImprimirVehiculo();
        
    }
}
