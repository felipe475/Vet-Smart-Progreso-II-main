package modulo.citas;

import data.management.Cita;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class GestionCitas {

    private ArrayList<Cita> citas;
    private HashMap<String, Cita> citasPorCodigo;
    private PriorityQueue<Cita> colaPrioridad;

    public GestionCitas() {
        citas = new ArrayList<>();
        citasPorCodigo = new HashMap<>();
        colaPrioridad = new PriorityQueue<>();
    }

    public boolean agregarCita(Cita cita) {

        if (cita == null) {
            return false;
        }

        if (cita.getCodigo() == null || cita.getCodigo().trim().isEmpty()) {
            return false;
        }

        if (cita.getMascota() == null) {
            return false;
        }

        if (cita.getFecha() == null || cita.getFecha().trim().isEmpty()) {
            return false;
        }

        if (cita.getHora() == null || cita.getHora().trim().isEmpty()) {
            return false;
        }

        if (cita.getMotivo() == null || cita.getMotivo().trim().isEmpty()) {
            return false;
        }

        if (cita.getPrioridad() == null || cita.getPrioridad().trim().isEmpty()) {
            return false;
        }

        String prioridad = cita.getPrioridad().toLowerCase();

        if (!(prioridad.contains("emergencia")
                || prioridad.contains("alta")
                || prioridad.contains("media")
                || prioridad.contains("baja"))) {
            return false;
        }

        if (citasPorCodigo.containsKey(cita.getCodigo())) {
            return false;
        }

        citas.add(cita);
        citasPorCodigo.put(cita.getCodigo(), cita);
        colaPrioridad.add(cita);

        return true;
    }

    public Cita buscarPorCodigo(String codigo) {
        return citasPorCodigo.get(codigo);
    }

    public boolean cancelarCita(String codigo) {

        Cita cita = citasPorCodigo.remove(codigo);

        if (cita == null) {
            return false;
        }

        cita.setEstado("Cancelada");

        citas.remove(cita);
        colaPrioridad.remove(cita);

        return true;
    }

    public boolean reprogramarCita(String codigo, String nuevaFecha, String nuevaHora) {

        Cita cita = buscarPorCodigo(codigo);

        if (cita == null) {
            return false;
        }

        if (nuevaFecha == null || nuevaFecha.trim().isEmpty()
                || nuevaHora == null || nuevaHora.trim().isEmpty()) {
            return false;
        }

        colaPrioridad.remove(cita);

        cita.setFecha(nuevaFecha);
        cita.setHora(nuevaHora);

        colaPrioridad.add(cita);

        return true;
    }

    public Cita atenderSiguiente() {

        Cita cita = colaPrioridad.poll();

        if (cita != null) {
            cita.setEstado("Atendida");
            citas.remove(cita);
            citasPorCodigo.remove(cita.getCodigo());
        }

        return cita;
    }

    public String listarTodos() {

        if (citas.isEmpty()) {
            return "No hay citas pendientes.";
        }

        StringBuilder sb = new StringBuilder();

        for (Cita cita : citas) {
            sb.append(cita).append("\n");
        }

        return sb.toString();
    }

    public ArrayList<Cita> getCitas() {
        return citas;
    }

    public void cargarListaExterna(ArrayList<Cita> listaCargada) {

        citas.clear();
        citasPorCodigo.clear();
        colaPrioridad.clear();

        for (Cita cita : listaCargada) {
            agregarCita(cita);
        }
    }
}