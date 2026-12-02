

public class Poliza {
    private int cod_poliza;
    private double precio;
    private String Caracteristicas;

public Poliza(){

}

public Poliza ( double precio, String Caracteristicas){
    this.precio = precio;
    this.Caracteristicas = Caracteristicas;
}
public Poliza (Poliza otro){
    this.precio = otro.getPrecio();
    this.Caracteristicas = otro.getCaracteristicas();
}

    public int getCod_poliza() {
        return cod_poliza;
    }
    public void setCod_poliza(int cod_poliza) {
        this.cod_poliza = cod_poliza;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getCaracteristicas() {
        return Caracteristicas;
    }
    public void setCaracteristicas(String caracteristicas) {
        Caracteristicas = caracteristicas;
    }
    public void ImprimirPoliza(){
        System.out.println("Este es el precio de la poliza: " +precio);
        System.out.println("Estas son las caracteristicas de la poliza: " +Caracteristicas);
    }
}
