package modulo.clientes;

import data.management.Cliente;
import java.util.ArrayList;
import java.util.HashMap;

public class GestionClientes {

    private ArrayList<Cliente> clientes;
    private HashMap<String, Cliente> clientesPorId;

    public GestionClientes() {

        clientes = new ArrayList<>();
        clientesPorId = new HashMap<>();

        cargarCliente(new Cliente("C001", "Carlos Perez", "0991234567"));
        cargarCliente(new Cliente("C002", "Maria Lopez", "0987654321"));
        cargarCliente(new Cliente("C003", "Juan Torres", "0976543210"));
        cargarCliente(new Cliente("C004", "Ana Ruiz", "0965432109"));
        cargarCliente(new Cliente("C005", "Luis Sanchez", "0954321098"));
        cargarCliente(new Cliente("C006", "Sofia Mena", "0943210987"));
        cargarCliente(new Cliente("C007", "Pedro Castro", "0932109876"));
        cargarCliente(new Cliente("C008", "Daniela Flores", "0921098765"));
        cargarCliente(new Cliente("C009", "Andres Vega", "0910987654"));
        cargarCliente(new Cliente("C010", "Valeria Ortiz", "0998765432"));
        cargarCliente(new Cliente("C011", "Miguel Herrera", "0988877665"));
        cargarCliente(new Cliente("C012", "Camila Romero", "0977788990"));
        cargarCliente(new Cliente("C013", "Javier Morales", "0966677889"));
        cargarCliente(new Cliente("C014", "Fernanda Silva", "0955566778"));
        cargarCliente(new Cliente("C015", "Diego Paredes", "0944455667"));
    }

    private void cargarCliente(Cliente cliente) {
        clientes.add(cliente);
        clientesPorId.put(cliente.getIdCliente().toLowerCase(), cliente);
    }

    public boolean agregarCliente(Cliente cliente) {

        if (cliente == null) {
            return false;
        }

        if (cliente.getIdCliente() == null || cliente.getIdCliente().trim().isEmpty()) {
            return false;
        }

        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            return false;
        }

        if (cliente.getTelefono() == null || cliente.getTelefono().trim().isEmpty()) {
            return false;
        }

        if (clientesPorId.containsKey(cliente.getIdCliente().toLowerCase())) {
            return false;
        }

        cargarCliente(cliente);
        return true;
    }

    public boolean actualizarDatos(String idCliente, String nombre, String telefono) {

        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            return false;
        }

        cliente.setNombre(nombre);
        cliente.setTelefono(telefono);

        return true;
    }

    public boolean eliminarCliente(String idCliente) {

        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            return false;
        }

        clientes.remove(cliente);
        clientesPorId.remove(idCliente.toLowerCase());

        return true;
    }

    public Cliente buscarClientePorId(String idCliente) {

        if (idCliente == null) {
            return null;
        }

        return clientesPorId.get(idCliente.toLowerCase());
    }

    public int buscarNombreSecuencial(String nombre) {

        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }

    public int buscarId(String idCliente) {

        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            return -1;
        }

        return clientes.indexOf(cliente);
    }

    public void ordenarPorNombre() {

        for (int i = 0; i < clientes.size() - 1; i++) {
            for (int j = 0; j < clientes.size() - 1 - i; j++) {

                if (clientes.get(j).getNombre()
                        .compareToIgnoreCase(clientes.get(j + 1).getNombre()) > 0) {

                    Cliente aux = clientes.get(j);
                    clientes.set(j, clientes.get(j + 1));
                    clientes.set(j + 1, aux);
                }
            }
        }
    }

    public String listarTodos() {

        if (clientes.isEmpty()) {
            return "No hay clientes registrados.";
        }

        StringBuilder sb = new StringBuilder();

        for (Cliente cliente : clientes) {
            sb.append(cliente).append("\n-----------------------------\n");
        }

        return sb.toString();
    }

    public Cliente getCliente(int indice) {
        return clientes.get(indice);
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void cargarListaExterna(ArrayList<Cliente> listaCargada) {

        clientes.clear();
        clientesPorId.clear();

        for (Cliente cliente : listaCargada) {
            cargarCliente(cliente);
        }
    }
}