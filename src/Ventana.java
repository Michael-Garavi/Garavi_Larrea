import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Principal;
    private JComboBox comboBox1;
    private JTextArea areaCompras;
    private JTextField txtCedula;
    private JButton btnComprar;
    private JButton btnTotal;
    private JTextField txtEntradas;
    private JTextPane txtTotal1;
    private JTextPane txtTotal2;
    private JTextPane txtTotal3;



    private Peliculas pelis = new Peliculas("PIRATAS", "NARUTO", "ANTMAN");
    private Cine cine = new Cine(pelis);


    public Ventana() {
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String pelicula = (String) comboBox1.getSelectedItem();
                String cedula = txtCedula.getText().trim();
                String entradasStr = txtEntradas.getText().trim();

                try {
                    int cantidad = Integer.parseInt(entradasStr);
                    Compras compra = cine.comprar(pelicula, cedula, cantidad);

                    areaCompras.append("Película: " + compra.getPelicula() +
                            ", Cédula: " + compra.getCedula() +
                            ", Entradas: " + compra.getCantidad() +
                            ", Total: $" + (compra.getCantidad() * cine.getPrecio()) + "\n");


                    txtCedula.setText("");
                    txtEntradas.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Principal, "Cantidad inválida. Debe ser un número entre 1 y 5.");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(Principal, ex.getMessage());
                }

            }

        });
        btnTotal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarTotales();
            }
        });
    }
    private void actualizarTotales() {
        txtTotal1.setText("PIRATAS GANANCIAS: $" + cine.ingresosPiratas());
        txtTotal2.setText("NARUTO GANACIA: $" + cine.ingresosNaruto());
        txtTotal3.setText("ANTMAN GANANCIA: $" + cine.ingresosAntman());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}