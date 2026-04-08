public class Profesor {
    private String nombre;
    private float promedio;
    String materia;
    int estudiantes;

    public Profesor(String nombre, float promedio, String materia, int estudiantes){
        this.nombre =nombre;
        this.promedio = promedio;
        this.materia = materia;
        this.estudiantes = estudiantes;
    }

    public void setPromedio(float promedio) {
        if(promedio > 0 && promedio<20){
            this.promedio = promedio;
        }else{
            System.out.println("Mal ingreso de promedios");
        }
    }
    public void setEstudiantes(int estudiantes){
        if (estudiantes >= 0){
            this.estudiantes = estudiantes;
        }else{
            System.out.println("Estudiantes no asignados");
        }
    }
    public void mostrar(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Materia: " + materia);
        System.out.println("Numero de estudiantes: " + estudiantes);
        System.out.println("Promedio: " + promedio);

    }
}
