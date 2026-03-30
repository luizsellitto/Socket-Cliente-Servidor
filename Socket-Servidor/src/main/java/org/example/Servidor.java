package org.example;

import org.example.dispatcher.MiniDispatcher;

import java.net.*;
import java.io.*;

public class Servidor {

        void main() throws Exception {
        ServerSocket server = new ServerSocket(8080);
        MiniDispatcher dispatcher = new MiniDispatcher();

        System.out.println("Servidor rodando na porta 8080...");

        while (true)
        {
            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String requisicao = in.readLine();
            String resposta = dispatcher.executar(requisicao);

            out.println(resposta);
            socket.close();
        }
    }
}