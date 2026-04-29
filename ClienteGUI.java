package ClientServerSwing;

import javax.swing.*;
import java.awt.*;

//versión base de acá empiezo las modificaciones
public class ClienteGUI extends JFrame {
    private JTextArea areaChat;
    private JTextField campoMensaje;
    private JButton botonEnviar;
    private Cliente controlador;
    private JPanel panel1;
    private JScrollPane panelPrincipal;
    String nombre;




    public ClienteGUI() {
        // Pedir nombre de usuario
        nombre = JOptionPane.showInputDialog(this, "Ingresa tu nombre:", "Usuario");
        if (nombre == null || nombre.trim().isEmpty()) {
            System.exit(0);
        }

        setTitle("Chat "+ nombre);
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);



        // Conectar al servidor
        try {
            controlador = new Cliente(nombre);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudo conectar al servidor");
            System.exit(0);
        }

        // UI
        areaChat = new JTextArea();
        areaChat.setEditable(false);
        add(new JScrollPane(areaChat), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout());
        campoMensaje = new JTextField();
        botonEnviar = new JButton("Enviar");
        inferior.add(campoMensaje, BorderLayout.CENTER);
        inferior.add(botonEnviar, BorderLayout.EAST);
        add(inferior, BorderLayout.SOUTH);

        botonEnviar.addActionListener(e -> enviar());
        campoMensaje.addActionListener(e -> enviar());

        controlador.setGui(this);
    }

    private void enviar() {
        String texto = campoMensaje.getText().trim();
        if (!texto.isEmpty()) {
            controlador.enviarMensaje(texto);
            campoMensaje.setText("");
        }
    }

    public void mostrarMensaje(String msg) {
        SwingUtilities.invokeLater(() -> areaChat.append(msg + "\n"));
    }
}
