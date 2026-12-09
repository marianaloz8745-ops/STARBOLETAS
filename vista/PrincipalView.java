package vista;

import javax.swing.*;
import java.awt.*;

public class PrincipalView extends JFrame {

    public PrincipalView() {

        setTitle("STARBOLETAS");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        // =========================
        // PANEL EVENTOS
        // =========================

        JPanel eventos = new JPanel(null);

        ImageIcon logo = new ImageIcon(
                getClass().getResource("/imagenes/logo.png"));

        Image logoEscalado =
                logo.getImage().getScaledInstance(
                        180, 60,
                        Image.SCALE_SMOOTH);

        JLabel lblLogo = new JLabel(
                new ImageIcon(logoEscalado));

        lblLogo.setBounds(20, 10, 180, 60);

        eventos.add(lblLogo);

        JLabel tituloEventos =
                new JLabel("PRÓXIMOS CONCIERTOS");

        tituloEventos.setFont(
                new Font("Segoe UI",
                        Font.BOLD, 24));

        tituloEventos.setBounds(280, 20, 350, 30);

        eventos.add(tituloEventos);

        String[] imagenes = {
    "/imagenes/shakira.jpg",
    "/imagenes/coldplay.jpg",
    "/imagenes/karol g.jpg"
};

        final int[] indice = {0};

        ImageIcon iconoInicial = new ImageIcon(
                getClass().getResource(imagenes[0]));

        Image imagenInicial =
                iconoInicial.getImage().getScaledInstance(
                        400, 250,
                        Image.SCALE_SMOOTH);

        JLabel lblImagen =
                new JLabel(new ImageIcon(imagenInicial));

        lblImagen.setBounds(250, 100, 400, 250);

        eventos.add(lblImagen);

        JButton btnAnterior =
                new JButton("Anterior");

        btnAnterior.setBounds(120, 200, 100, 35);

        eventos.add(btnAnterior);

        JButton btnSiguiente =
                new JButton("Siguiente");

        btnSiguiente.setBounds(680, 200, 100, 35);

        eventos.add(btnSiguiente);

        btnAnterior.addActionListener(e -> {

            indice[0]--;

            if (indice[0] < 0) {
                indice[0] = imagenes.length - 1;
            }

            ImageIcon icono =
                    new ImageIcon(
                            getClass().getResource(
                                    imagenes[indice[0]]));

            Image img =
                    icono.getImage().getScaledInstance(
                            400, 250,
                            Image.SCALE_SMOOTH);

            lblImagen.setIcon(
                    new ImageIcon(img));
        });

        btnSiguiente.addActionListener(e -> {

            indice[0]++;

            if (indice[0] >= imagenes.length) {
                indice[0] = 0;
            }

            ImageIcon icono =
                    new ImageIcon(
                            getClass().getResource(
                                    imagenes[indice[0]]));

            Image img =
                    icono.getImage().getScaledInstance(
                            400, 250,
                            Image.SCALE_SMOOTH);

            lblImagen.setIcon(
                    new ImageIcon(img));
        });

        // =========================
        // PANEL COMPRA
        // =========================

        JPanel compra = new JPanel(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 100, 25);

        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(130, 30, 180, 25);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(30, 70, 100, 25);

        JTextField txtApellido = new JTextField();
        txtApellido.setBounds(130, 70, 180, 25);

        JLabel lblEvento = new JLabel("Evento:");
        lblEvento.setBounds(30, 110, 100, 25);

        String[] eventosLista = {
                "Shakira",
                "Coldplay",
                "Karol G"
        };

        JComboBox<String> cbEvento =
                new JComboBox<>(eventosLista);

        cbEvento.setBounds(130, 110, 180, 25);

        JLabel lblCantidad = new JLabel("Boletas:");
        lblCantidad.setBounds(30, 150, 100, 25);

        JSpinner spCantidad =
                new JSpinner(
                        new SpinnerNumberModel(
                                1, 1, 3, 1));

        spCantidad.setBounds(130, 150, 60, 25);

        JRadioButton rbDebito =
                new JRadioButton("Débito");

        rbDebito.setBounds(30, 210, 100, 25);

        JRadioButton rbCredito =
                new JRadioButton("Crédito");

        rbCredito.setBounds(130, 210, 100, 25);

        ButtonGroup grupo =
                new ButtonGroup();

        grupo.add(rbDebito);
        grupo.add(rbCredito);

        JButton btnComprar =
                new JButton("Comprar");

        btnComprar.setBounds(80, 280, 150, 35);

        btnComprar.setBackground(
                new Color(231, 71, 145));

        btnComprar.setForeground(
                Color.WHITE);

        JTextArea areaResumen =
                new JTextArea();

        JScrollPane scroll =
                new JScrollPane(areaResumen);

        scroll.setBounds(420, 40, 350, 280);

        compra.add(lblNombre);
        compra.add(txtNombre);

        compra.add(lblApellido);
        compra.add(txtApellido);

        compra.add(lblEvento);
        compra.add(cbEvento);

        compra.add(lblCantidad);
        compra.add(spCantidad);

        compra.add(rbDebito);
        compra.add(rbCredito);

        compra.add(btnComprar);
        compra.add(scroll);

        btnComprar.addActionListener(e -> {

            String pago = "";

            if (rbDebito.isSelected()) {
                pago = "Débito";
            }

            if (rbCredito.isSelected()) {
                pago = "Crédito";
            }

            int cantidad =
                    Integer.parseInt(
                            spCantidad.getValue().toString());

            int precio = 150000;
            int total = cantidad * precio;

            areaResumen.setText(
                    "RESUMEN DE COMPRA\n\n"
                            + "Cliente: "
                            + txtNombre.getText()
                            + " "
                            + txtApellido.getText()
                            + "\n\nEvento: "
                            + cbEvento.getSelectedItem()
                            + "\nBoletas: "
                            + cantidad
                            + "\nPago: "
                            + pago
                            + "\n\nTOTAL: $"
                            + total
            );
        });

        // =========================
        // CERRAR SESION
        // =========================

        JPanel cerrar = new JPanel();

        JButton btnCerrar =
                new JButton("Cerrar sesión");

        btnCerrar.setBackground(
                new Color(231, 71, 145));

        btnCerrar.setForeground(
                Color.WHITE);

        btnCerrar.addActionListener(e -> {

            new LoginView().setVisible(true);
            dispose();

        });

        cerrar.add(btnCerrar);

        tabs.add("Eventos", eventos);
        tabs.add("Compra", compra);
        tabs.add("Cerrar sesión", cerrar);

        add(tabs);
    }
}
