package interfaces;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import data.DataProductos;
import entidades.Productos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.Timer;
import java.awt.Toolkit;

public class PantallaVentas {

    private JFrame frmCecypos;
    private JTextField txtCodigo;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;
    private JLabel lblFechaHora;

    private DataProductos data = new DataProductos();
    private JTextField textField;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                PantallaVentas window = new PantallaVentas();

                window.frmCecypos.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();
            }
        });
    }

    public PantallaVentas() {

        initialize();
    }

    private void initialize() {

        frmCecypos = new JFrame();

        frmCecypos.setIconImage(
                Toolkit.getDefaultToolkit().getImage(
                        "C:\\Users\\juanc\\OneDrive\\Escritorio\\Imagenes_PNG\\Eleven.png"
                )
        );

        frmCecypos.setTitle("CECY_POS");
        frmCecypos.setBounds(100, 100, 899, 586);
        frmCecypos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmCecypos.getContentPane().setLayout(null);
 
        JButton btnProductos = new JButton("Productos");

        btnProductos.setIcon(
                redimensionar(32, 32, "/img/Productos.png")
        );

        btnProductos.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnProductos.setHorizontalTextPosition(SwingConstants.CENTER);
        btnProductos.setBounds(10, 10, 120, 60);

        frmCecypos.getContentPane().add(btnProductos);

        btnProductos.addActionListener(e -> new PantallaProductos().mostrar());

        JButton btnSalir = new JButton("Salir");

        btnSalir.setIcon(
                redimensionar(32, 32, "/img/Salir.png")
        );

        btnSalir.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnSalir.setHorizontalTextPosition(SwingConstants.CENTER);
        btnSalir.setBounds(760, 10, 110, 60);

        frmCecypos.getContentPane().add(btnSalir);

        btnSalir.addActionListener(e -> {

            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Estas seguro de salir?",
                    "Salir",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcion == JOptionPane.YES_OPTION) {

                JOptionPane.showMessageDialog(null, "ÑI");

                System.exit(0);

            } else {

                JOptionPane.showMessageDialog(null, "BEÑO");
            }
        });
        
        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(20, 98, 67, 14);

        frmCecypos.getContentPane().add(lblCliente);

        textField = new JTextField();
        textField.setBounds(140, 90, 250, 20);

        frmCecypos.getContentPane().add(textField);

        JLabel lblCodigo = new JLabel("Código Barras:");
        lblCodigo.setBounds(20, 123, 120, 20);

        frmCecypos.getContentPane().add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(140, 121, 250, 25);

        frmCecypos.getContentPane().add(txtCodigo);

        JButton btnAgregar = new JButton("Agregar Producto");

        btnAgregar.setIcon(
                redimensionar(32, 32, "/img/Agregar_producto.png")
        );

        btnAgregar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAgregar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnAgregar.setBounds(400, 83, 160, 60);

        frmCecypos.getContentPane().add(btnAgregar);

        JButton btnBuscar = new JButton("Buscar Producto");

        btnBuscar.setIcon(
                redimensionar(32, 32, "/img/Buscar_producto.png")
        );

        btnBuscar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnBuscar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnBuscar.setBounds(570, 83, 160, 60);

        frmCecypos.getContentPane().add(btnBuscar);

        modelo = new DefaultTableModel(
                new Object[]{"Código", "Nombre", "Precio", "Cantidad", "Subtotal"},
                0
        );

        tabla = new JTable(modelo);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(10, 167, 850, 250);

        frmCecypos.getContentPane().add(scrollPane);

        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setBounds(695, 438, 150, 30);

        frmCecypos.getContentPane().add(lblTotal);

        lblFechaHora = new JLabel("");
        lblFechaHora.setBounds(500, 28, 250, 20);

        frmCecypos.getContentPane().add(lblFechaHora);

        JButton btnCobrar = new JButton("Cobrar");

        btnCobrar.setIcon(
                redimensionar(32, 32, "/img/Cobrar.png")
        );

        btnCobrar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnCobrar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnCobrar.setBounds(554, 428, 120, 50);

        frmCecypos.getContentPane().add(btnCobrar);

        btnAgregar.addActionListener(e -> agregarProducto());

        btnBuscar.addActionListener(e -> agregarProducto());

        txtCodigo.addActionListener(e -> agregarProducto());

        btnCobrar.addActionListener(e -> {

            double total = 0;

            for (int i = 0; i < modelo.getRowCount(); i++) {

                total += (double) modelo.getValueAt(i, 4);
            }

            Cobro.totalPagar = total;

            Cobro.main(null);

            frmCecypos.dispose();
        });

        Timer timer = new Timer(1000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                LocalDateTime ahora = LocalDateTime.now();

                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy - HH:mm:ss"
                        );

                lblFechaHora.setText(
                        ahora.format(formatter)
                );
            }
        });

        timer.start();
    }

    private void agregarProducto() {

        String codigo = txtCodigo.getText().trim();

        if (codigo.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "No has ingresado codigo de barras"
            );

            txtCodigo.requestFocus();

            return;
        }

        Productos p = data.buscarPorCodigo(codigo);

        if (p == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Producto no encontrado"
            );

            txtCodigo.setText("");

            txtCodigo.requestFocus();

            return;
        }

        if (p.getStock() <= 0) {

            JOptionPane.showMessageDialog(
                    null,
                    "No hay stock disponible"
            );

            txtCodigo.setText("");

            txtCodigo.requestFocus();

            return;
        }

        for (int i = 0; i < modelo.getRowCount(); i++) {

            if (modelo.getValueAt(i, 0).equals(codigo)) {

                int cantidad =
                        (int) modelo.getValueAt(i, 3) + 1;

                if (cantidad > p.getStock()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Stock insuficiente"
                    );

                    return;
                }

                double subtotal =
                        cantidad * p.getPrecioVenta();

                modelo.setValueAt(cantidad, i, 3);

                modelo.setValueAt(subtotal, i, 4);

                actualizarTotal();

                txtCodigo.setText("");

                return;
            }
        }

        modelo.addRow(new Object[]{
                p.getCodigoBarras(),
                p.getNombre(),
                p.getPrecioVenta(),
                1,
                p.getPrecioVenta()
        });

        actualizarTotal();

        txtCodigo.setText("");
    }

    private void actualizarTotal() {

        double total = 0;

        for (int i = 0; i < modelo.getRowCount(); i++) {

            total += (double) modelo.getValueAt(i, 4);
        }

        lblTotal.setText("Total: $" + total);
    }

    public ImageIcon redimensionar(int w, int h, String ruta) {

        ImageIcon icono =
                new ImageIcon(
                        PantallaVentas.class.getResource(ruta)
                );

        Image imagen =
                icono.getImage().getScaledInstance(
                        w,
                        h,
                        Image.SCALE_SMOOTH
                );

        return new ImageIcon(imagen);
    }
}