
public class Cliente1 {
    private int cod_cliente;
    private String apellidos;
    private String nombre;
    private int edad;
    private String dirección;

//Constructor por defecto
public Cliente1 (){

}

//Constructor con parametros
public Cliente1 (String dirección, String apellidos, String nombre){ // He considerado solo poner esos parametros porque creo q son los mas importantes
    this.nombre = nombre;
    this.apellidos = apellidos;
    this.dirección = dirección;

}

public Cliente1 (Cliente1 otro){
    this.nombre = otro.getNombre();
    this.apellidos = otro.getApellidos();
    this.dirección = otro.getDirección();
}

    public int getCod_cliente() {
        return cod_cliente;
    }
    public void setCod_cliente(int cod_cliente) {
        this.cod_cliente = cod_cliente;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getDirección() {
        return dirección;
    }
    public void setDirección(String dirección) {
        this.dirección = dirección;
    }
    
    public void ImprimeCliente(){
        System.out.println("Este es el nombre del cliente: " +nombre);
        System.out.println("Este es el apellido del cliente: " +apellidos);
        System.out.println("Esta es la dirección del cliente: " +dirección);
    }
}
