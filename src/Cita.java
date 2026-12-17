public class Cita {
    private String nombreMascota;
    private String tipoAnimal;
    private String fecha;
    private String motivo;

    public Cita(String nombreMascota, String tipoAnimal, String fecha, String motivo) {
        this.nombreMascota = nombreMascota;
        this.tipoAnimal = tipoAnimal;
        this.fecha = fecha;
        this.motivo = motivo;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public String getTipoAnimal() {
        return tipoAnimal;
    }

    public String getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String toString() {
        return nombreMascota + " (" + tipoAnimal + ") - " + fecha + " - " + motivo;
    }
}