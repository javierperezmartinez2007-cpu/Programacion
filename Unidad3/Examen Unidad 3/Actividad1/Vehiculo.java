

public class Vehiculo {
    private int cod_vehiculo;
    private String modelo;
    private int Matricula ;
    private Cliente1 cliente;
    private Siniestro siniestro;
    private Poliza poliza;
   

    
    //Constructor por defecto
    public Vehiculo(){

    }

    //Constructor con parametros 
    public Vehiculo(int cod_vehiculo, String modelo, int matricula, Cliente1 cliente, Siniestro siniestro, Poliza poliza){
        this.cod_vehiculo = cod_vehiculo;
        this.modelo = modelo;
        this.Matricula = matricula;
        this.cliente = cliente;
        this.siniestro = siniestro;
        this.poliza = poliza;
    }

    public Vehiculo(Vehiculo otro){
        this.cod_vehiculo = otro.getCod_vehiculo();
        this.modelo = otro.getModelo();
        this.Matricula = otro.getMatricula(); 
        this.cliente = otro.getCliente();
        this.siniestro = otro.getSiniestro();
        this.poliza = otro.poliza;
    }
    public int getCod_vehiculo() {
        return cod_vehiculo;
    }


    public void setCod_vehiculo(int cod_vehiculo) {
        this.cod_vehiculo = cod_vehiculo;
    }


    public String getModelo() {
        return modelo;
    }


    public void setModelo(String modelo) {
        this.modelo = modelo;
    }


    public int getMatricula() {
        return Matricula;
    }


    public void setMatricula(int matricula) {
        Matricula = matricula;
    }


public Cliente1 getCliente() {
    return cliente;
}

public void setCliente(Cliente1 cliente) {
    this.cliente = cliente;
}

public Siniestro getSiniestro() {
    return siniestro;
}

public void setSiniestro(Siniestro siniestro) {
    this.siniestro = siniestro;
}

public Poliza getPoliza() {
    return poliza;
}

public void setPoliza(Poliza poliza) {
    this.poliza = poliza;
}
public void ImprimirVehiculo(){
    System.out.println("Este es el codigo del Vehiculo: " +cod_vehiculo);
    System.out.println("Este es el modelo del Vehiculo: " +modelo);
    System.out.println("Esta es la matricula del vehiculo: " +Matricula);
    System.out.println("El Cliente afectado es : " +cliente);
    System.out.println("La informaciondel sinietro es : " +siniestro);
    System.out.println("La poliza del vehiculo es: " +poliza );
}

}
