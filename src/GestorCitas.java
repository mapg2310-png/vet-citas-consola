import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorCitas {
    private List<Cita> citas = new ArrayList<>();
    private static final String ARCHIVO = "citas.txt";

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

    public void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Cita c : citas) {
                pw.println(c.getNombreMascota() + ";" + c.getTipoAnimal() + ";" + c.getFecha() + ";" + c.getMotivo());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargar() {
        File f = new File(ARCHIVO);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");
                if (p.length == 4) {
                    citas.add(new Cita(p[0], p[1], p[2], p[3]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
    }
}