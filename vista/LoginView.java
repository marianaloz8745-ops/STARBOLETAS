package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;

    public LoginView() {

        setTitle("STARBOLETAS");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // LOGO
       ImageIcon iconoOriginal = new ImageIcon(
        getClass().getResource("/imagenes/logo.png"));

Image imagen = iconoOriginal.getImage();

Image imagenEscalada =
        imagen.getScaledInstance(
                300, 100,
                Image.SCALE_SMOOTH);

ImageIcon icono =
        new ImageIcon(imagenEscalada);

JLabel lblLogo = new JLabel(icono);
        lblLogo.setBounds(120, 20, 350, 100);
        add(lblLogo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(120, 140, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(220, 140, 180, 25);
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(120, 190, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(220, 190, 180, 25);
        add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(220, 260, 150, 35);
        btnIngresar.setBackground(new Color(231, 71, 145));
        btnIngresar.setForeground(Color.WHITE);

        add(btnIngresar);

        btnIngresar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String usuario = txtUsuario.getText();
                String password = new String(txtPassword.getPassword());

                if (usuario.equals("Operario")
                        && password.equals("Caliventas")) {

                    PrincipalView principal = new PrincipalView();
                    principal.setVisible(true);
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(null,
                            "Datos incorrectos");

                }
            }
        });
    }
}