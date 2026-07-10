package vista;

import controlador.ProyectoControlador;

import javax.swing.*;
import java.awt.*;

public class MainGui {

    public static void main(String[] args) {

        ProyectoControlador.getInstance().createDatosParaPrueba();

        JFrame ventana = new JFrame("Sistema de gestión de proyectos y tareas");

        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(600,400);
        ventana.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,1,10,10));

        JButton btnProyecto = new JButton("Crear proyecto");
        JButton btnPersona = new JButton("Crear persona");
        JButton btnTarea = new JButton("Crear tarea");
        JButton btnListado = new JButton("Personas y tareas de un proyecto");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnProyecto);
        panel.add(btnPersona);
        panel.add(btnTarea);
        panel.add(btnListado);
        panel.add(btnSalir);

        ventana.add(panel);

        btnProyecto.addActionListener(e -> {
        });

        btnPersona.addActionListener(e -> {
        });

        btnTarea.addActionListener(e -> {
        });

        btnListado.addActionListener(e -> {
        });

        btnSalir.addActionListener(e -> {
            System.exit(0);
        });

        ventana.setVisible(true);
    }
}