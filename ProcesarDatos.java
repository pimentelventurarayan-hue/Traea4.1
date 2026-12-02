


public class ProcesarDatos {

    // Variables privadas para guardar la información
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    // Método para recibir y guardar los datos
    public void capturarDatos(String matricula, String nombres,
                              String apellidos, String cuatrimestre) {

        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestre = cuatrimestre;
    }

    // Método para presentar la información
    public String presentarDatos() {

        return """
               DATOS DEL PARTICIPANTE
               
               Matr\u00edcula: """ + matricula + "\n"
                + "Nombres: " + nombres + "\n"
                + "Apellidos: " + apellidos + "\n"
                + "Cuatrimestre: " + cuatrimestre;
    }
}
