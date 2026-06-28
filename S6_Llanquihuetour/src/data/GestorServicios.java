package data;

import model.*;
import java.util.ArrayList;

public class GestorServicios {

    private ArrayList<ServicioTuristico> lista = new ArrayList<>();

    public void agregarServicio(ServicioTuristico s) {
        lista.add(s);
    }

    public void mostrarServicios() {
        for (ServicioTuristico s : lista) {
            System.out.println(s);
        }
    }
}
