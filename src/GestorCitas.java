import java.util.ArrayList;
import java.util.List;

public class GestorCitas {
    private List<Cita> citas = new ArrayList<>();

    public void anadir(Cita cita) {
        citas.add(cita);
    }

    public List<Cita> getCitas() {
        return citas;
    }

    public Cita buscarPorMascota(String nombre) {
        for (Cita c : citas) {
            if (c.getNombreMascota().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public boolean cancelar(String nombre) {
        Cita c = buscarPorMascota(nombre);
        if (c != null) {
            citas.remove(c);
            return true;
        }
        return false;
    }
}
