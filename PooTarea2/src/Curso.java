public class Curso {
    private String nombre;
    String codigo;
    int creditos;
    private int aula;

    public Curso(String nombre, String codigo, int creditos,int aula){
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.aula = aula;
    }

    public void setNombre(String nombre){
        if (nombre != ""){
            this.nombre = nombre;
        }else{
            System.out.println("Nombre no ingresado");
        }
    }
    public void setAula(int aula){
        if (aula > 0){
            this.aula = aula;
        }else{
            System.out.println("Edificio no identificado");
        }
    }
    public void mostrar(){
        System.out.println("Nombre:" + nombre);
        System.out.println("Codigo:" + codigo);
        System.out.println("Creditos:" + creditos);
        System.out.println("Aula:" + aula);
    }
}
