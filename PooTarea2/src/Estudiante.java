public class Estudiante {
    String nombre;
    String curso;
    private float notaF;
    private int matricula;

    public Estudiante(String nombre, String curso, float notaF, int matricula){
        this.nombre = nombre;
        this.curso = curso;
        this.matricula = matricula;
        this.notaF = notaF;
    }

    public void setMatricula(int matricula){
        if (matricula > 3){
            System.out.println("Ya no se puede matricular");
        } else if (matricula <= 0) {
            System.out.println("Error de ingreso");
        }else{
            this.matricula = matricula;
        }
    }

    public void setNotaF(int notaF) {
        if (notaF > 0) {
            this.notaF = notaF;
        }else{
            System.out.println("Nota incorrecta.");
        }
    }
    void mostrar(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Curso: " + curso);
        System.out.println("Matricula: " + matricula);
        System.out.println("Nota: " + notaF);

    }
}
