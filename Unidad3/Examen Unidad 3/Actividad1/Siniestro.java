

public class Siniestro {
    private int cod_siniestro;
    private String Colision_multiple;
    private String adelantamiento_indevido;
    private String exceso_velocidad;
    

//Constructor por defecto
public Siniestro(){

}

//Constructor con parametros
public Siniestro(int cod_siniestro, String Colision_multiple, String adelantamiento_indevido, String exceso_velocidad){
    this.cod_siniestro = cod_siniestro;
    this.Colision_multiple = Colision_multiple;
    this.adelantamiento_indevido = adelantamiento_indevido;
    this.exceso_velocidad = exceso_velocidad;
}

public Siniestro(Siniestro otro){
    this.cod_siniestro = otro.getCod_siniestro();
    this.Colision_multiple = otro.getColision_multiple();
    this.adelantamiento_indevido = otro.getAdelantamiento_indevido();
    this.exceso_velocidad = otro.getExceso_velocidad();
}

    public int getCod_siniestro() {
        return cod_siniestro;
    }
    public void setCod_siniestro(int cod_siniestro) {
        this.cod_siniestro = cod_siniestro;
    }
    public String getColision_multiple() {
        return Colision_multiple;
    }
    public void setColision_multiple(String colision_multiple) {
        Colision_multiple = colision_multiple;
    }
    public String getAdelantamiento_indevido() {
        return adelantamiento_indevido;
    }
    public void setAdelantamiento_indevido(String adelantamiento_indevido) {
        this.adelantamiento_indevido = adelantamiento_indevido;
    }
    public String getExceso_velocidad() {
        return exceso_velocidad;
    }
    public void setExceso_velocidad(String exceso_velocidad) {
        this.exceso_velocidad = exceso_velocidad;
    }
public void ImprimirSiniestro(){
    System.out.println("El siniestro fue causado por : " +exceso_velocidad);
    System.out.println("El siniestro fue causado por : " +adelantamiento_indevido);
    System.out.println("El siniestro fue causado por : " +Colision_multiple);
}
    
}
