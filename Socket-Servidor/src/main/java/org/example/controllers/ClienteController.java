package org.example.controllers;

import org.example.Model.Cliente;
import org.example.Service.ClienteService;
import org.example.annotations.*;

@MiniController("/clientes")
public class ClienteController {

    private ClienteService service = new ClienteService();

    @MiniPost("/criar")
    public String criar(String json)
    {
        String nome = json.split(":")[1]
                .replace("\"", "")
                .replace("}", "");

        Cliente c = service.criar(nome);

        return "{ \"id\": " + c.getId() + ", \"nome\": \"" + c.getNome() + "\" }";
    }

    @MiniGet("/listar")
    public String listar()
    {
        StringBuilder sb = new StringBuilder("[");
        for (Cliente c : service.listar()) {
            sb.append("{\"id\":")
                    .append(c.getId())
                    .append(",\"nome\":\"")
                    .append(c.getNome())
                    .append("\"},");
        }
        if (sb.charAt(sb.length()-1) == ',')
            sb.deleteCharAt(sb.length()-1);

        sb.append("]");
        return sb.toString();
    }
}