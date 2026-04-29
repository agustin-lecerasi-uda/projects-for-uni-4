package ClientServerSwing;

import java.io.*;
import java.net.*;
import java.util.*;

public class Servidor {
    private static final int PUERTO = 5000;
    private static Map<String, PrintWriter> clientes = Collections.synchronizedMap(new HashMap<>());

    public static void main(String[] args) {
        System.out.println("Servidor escuchando en puerto " + PUERTO + "...");
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            while (true) {
                Socket socket = servidor.accept();
                new Thread(new ManejadorCliente(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void conectarCliente(String usuario, PrintWriter out) {
        clientes.put(usuario, out);
        System.out.println("Clientes conectados: " + clientes.keySet());
    }

    public static void desconectarCliente(String usuario) {
        clientes.remove(usuario);
        System.out.println("Clientes conectados: " + clientes.keySet());
    }

    public static void broadcast(String mensaje) {
        synchronized (clientes) {
            for (PrintWriter writer : clientes.values()) {
                writer.println(mensaje);
            }
        }
    }
}
