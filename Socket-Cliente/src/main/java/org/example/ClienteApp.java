package org.example;

import java.net.*;
import java.io.*;

public class ClienteApp {

    void main() throws Exception {

        enviar("POST;/clientes/criar;{\"nome\":\"Ana\"}");
        enviar("POST;/clientes/criar;{\"nome\":\"Maria\"}");
        enviar("POST;/clientes/criar;{\"nome\":\"Luiz\"}");
        enviar("POST;/clientes/criar;{\"nome\":\"José\"}");
        enviar("GET;/clientes/listar");
        enviar("POST;/clientes/criar;{\"nome\":\"Fábio\"}");
        enviar("GET;/clientes/listar");
    }

    private static void enviar(String msg) throws Exception {
        Socket socket = new Socket("localhost", 8080);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        out.println(msg);

        System.out.println("Resposta: " + in.readLine());

        socket.close();
    }
}