package org.example.Service;

import java.util.*;
import org.example.Model.Cliente;

public class ClienteService {

    private List<Cliente> clientes = new ArrayList<>();
    private int contadorId = 1;

    public Cliente criar(String nome)
    {
        Cliente c = new Cliente(contadorId++, nome);
        clientes.add(c);
        return c;
    }

    public List<Cliente> listar()
    {
        return clientes;
    }

    public Cliente buscar(int id)
    {
        return clientes.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}