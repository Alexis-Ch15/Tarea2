public class Main{
    public static void main(){
        Profesor profe1 = new Profesor("Juan Carlos",15,"Sitemas Operativos", 45);
        profe1.mostrar();
        Profesor profe2 = new Profesor("Ivonne Maldonado",3,"Base de datos", 0);
        profe2.mostrar();
        Curso Gr1 = new Curso("Sistemas Operativos","TDSD253",3,45);
        Gr1.mostrar();
        Curso GR2 = new Curso("Base de datos","TDSD343",3,12);
        GR2.mostrar();
        Estudiante est1 = new Estudiante("Alexis Chasi","Sistemas Operativos",15,1);
        est1.mostrar();
        Estudiante est2 = new Estudiante("Andres Lopez", "Base de Datos",17,2);
        est2.mostrar();
    }
}