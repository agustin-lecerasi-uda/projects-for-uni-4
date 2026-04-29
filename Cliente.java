package ClientServerSwing;

import javax.swing.*;
import java.io.*;
import java.net.*;

public class Cliente {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private ClienteGUI gui;

    public Cliente(String nombre) throws IOException {
        this.socket = new Socket("localhost", 5000);
        this.out = new PrintWriter(socket.getOutputStream(), true);
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out.println(nombre);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClienteGUI ventana = new ClienteGUI();
            ventana.setVisible(true);
        });
    }

    public void setGui(ClienteGUI gui) {
        this.gui = gui;
        iniciarEscucha();
    }

    private void iniciarEscucha() {
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    gui.mostrarMensaje(msg);
                }
            } catch (IOException e) {
                gui.mostrarMensaje("⚠️ Desconectado del servidor");
            }
        }).start();
    }

    public void enviarMensaje(String texto) {
        if (out != null) out.println(texto);
    }

    public void desconectar() throws IOException {
        if (socket != null) socket.close();
    }
}
