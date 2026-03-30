package org.example.dispatcher;

import java.lang.reflect.*;
import java.util.*;
import org.example.annotations.*;
import org.example.controllers.*;

public class MiniDispatcher {

    private static class Rota {
        Object instancia;
        Method metodo;
        boolean isPost;
    }

    private Map<String, Rota> rotas = new HashMap<>();

    public MiniDispatcher() throws Exception
    {
        registrarController(new ClienteController());
    }

    private void registrarController(Object controller)
    {
        Class<?> clazz = controller.getClass();

        if (!clazz.isAnnotationPresent(MiniController.class)) return;

        String base = clazz.getAnnotation(MiniController.class).value();

        for (Method m : clazz.getDeclaredMethods())
        {
            if (m.isAnnotationPresent(MiniGet.class))
            {
                String path = base + m.getAnnotation(MiniGet.class).value();
                Rota r = new Rota();
                r.instancia = controller;
                r.metodo = m;
                r.isPost = false;
                rotas.put("GET;" + path, r);
            }

            if (m.isAnnotationPresent(MiniPost.class))
            {
                String path = base + m.getAnnotation(MiniPost.class).value();
                Rota r = new Rota();
                r.instancia = controller;
                r.metodo = m;
                r.isPost = true;
                rotas.put("POST;" + path, r);
            }
        }
    }

    public String executar(String requisicao) throws Exception
    {
        String[] partes = requisicao.split(";", 3);

        String chave = partes[0] + ";" + partes[1];
        Rota rota = rotas.get(chave);

        if (rota == null) return "404 - Rota não encontrada";

        if (rota.isPost)
        {
            return (String) rota.metodo.invoke(rota.instancia, partes[2]);
        }
        else
        {
            return (String) rota.metodo.invoke(rota.instancia);
        }
    }
}