package ClientServerSwing;

import java.io.*;
import java.net.Socket;

public class ManejadorCliente implements Runnable {
    private Socket socket;
    private String usuario;
    private PrintWriter out;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out = new PrintWriter(socket.getOutputStream(), true);
            usuario = in.readLine();

            if (usuario != null && !usuario.isEmpty()) {
                Servidor.conectarCliente(usuario, out);
                System.out.println("[" + usuario + "] conectado");

                String msg;
                while ((msg = in.readLine()) != null) {
                    String mensaje = "[" + usuario + "] : " + msg;
                    System.out.println(mensaje);
                    Servidor.broadcast(mensaje);
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            if (usuario != null) {
                Servidor.desconectarCliente(usuario);
                System.out.println("[" + usuario + "] desconectado");
            }
            try {
                socket.close();
            } catch (IOException e) {
                // ignorar
            }
        }
    }
}
