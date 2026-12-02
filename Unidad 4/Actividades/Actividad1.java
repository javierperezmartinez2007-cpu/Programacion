
public class Actividad1 { //Horario
    public static void main(String[] args) {
       String[][]Horario= {
        {"Entornos De Desarrollo","Sistemas Informaticos","Programacion","Lenguaje de Marcas","Sistemas Informaticos"},
        {"Lenguaje de marcas","Digitalización","Programación","Lenguaje de Marcas","Sistemas Informaticos"},
        {"Base de datos","IPPE","IPPE","Base de datos","Base de datos"},
        {"Sistemas Informaticos","Sostenibilidad","Base de datos","Programación","Entornos de Desarrolo"},
        {"Sistemas Informaticos","Programación","Base de datos","Programacion","Entornos de Desarrollo"},
        {"Programacion","Programacion","Programacion","Programacion","IPPE"}
    };
   
ImprimirHorario(Horario);
   
    
     
    
}
public static void ImprimirHorario(String[][]Horario){
        int dia=3;
        System.out.println("imprimir las asignaturas del dia " +dia);
        for(int i=0;i<6;i++){
            System.out.println(Horario[i][dia]);
        }
}
}
