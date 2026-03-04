public class datos {

    private String nombre, apellido;
    private double promedio, semestre, carnet;
    public datos(String nombre, String apellido, double promedio, double semestre, double carnet) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.promedio = promedio;
        this.semestre = semestre;
        this.carnet = carnet;
    }
    public datos() {
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
    public double getSemestre() {
        return semestre;
    }
    public void setSemestre(double semestre) {
        this.semestre = semestre;
    }
    public double getCarnet() {
        return carnet;
    }
    public void setCarnet(double carnet) {
        this.carnet = carnet;
    }

    
}