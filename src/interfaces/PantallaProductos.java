package interfaces;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import data.DataProductos;
import entidades.Productos;

import java.awt.Image;
import java.util.List;
import java.awt.Toolkit;

public class PantallaProductos {

    private JFrame frmCecypos;
    private JTextField txtCodigoBarras;
    private JTextField txtNombre;
    private JTable table;

    private DefaultTableModel modelo;

    private JSlider sliderPrecio;
    private JSlider sliderStock;
    private JLabel lblValorPrecio;
    private JLabel lblValorStock;
    private JLabel lblNewLabel;
    private JLabel lblNombre;
    private JLabel lblPrecioVenta;
    private JLabel lblStock;

    public static void main(String[] args) {
        PantallaProductos window = new PantallaProductos();
        window.mostrar();
    }

    public PantallaProductos() {

        frmCecypos = new JFrame();
        frmCecypos.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\juanc\\OneDrive\\Escritorio\\Imagenes_PNG\\Eleven.png"));
        frmCecypos.setTitle("CECY_POS");
        frmCecypos.setBounds(100, 100, 520, 500);
        frmCecypos.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmCecypos.getContentPane().setLayout(null);

        lblNewLabel = new JLabel("Codigo Barra");
        lblNewLabel.setBounds(23, 49, 100, 14);
        frmCecypos.getContentPane().add(lblNewLabel);

        lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(23, 77, 100, 14);
        frmCecypos.getContentPane().add(lblNombre);

        lblPrecioVenta = new JLabel("Precio Venta");
        lblPrecioVenta.setBounds(23, 105, 100, 14);
        frmCecypos.getContentPane().add(lblPrecioVenta);

        lblStock = new JLabel("Stock");
        lblStock.setBounds(23, 142, 100, 14);
        frmCecypos.getContentPane().add(lblStock);

        txtCodigoBarras = new JTextField();
        txtCodigoBarras.setBounds(141, 46, 120, 20);
        frmCecypos.getContentPane().add(txtCodigoBarras);

        txtNombre = new JTextField();
        txtNombre.setBounds(141, 74, 120, 20);
        frmCecypos.getContentPane().add(txtNombre);

        lblValorPrecio = new JLabel("0");
        lblValorPrecio.setBounds(320, 117, 50, 14);
        frmCecypos.getContentPane().add(lblValorPrecio);

        lblValorStock = new JLabel("0");
        lblValorStock.setBounds(320, 153, 50, 14);
        frmCecypos.getContentPane().add(lblValorStock);

        sliderPrecio = new JSlider(0, 100, 0);
        sliderPrecio.setBounds(120, 105, 180, 26);
        frmCecypos.getContentPane().add(sliderPrecio);

        sliderPrecio.addChangeListener(e ->
            lblValorPrecio.setText(String.valueOf(sliderPrecio.getValue()))
        );

        sliderStock = new JSlider(0, 100, 0);
        sliderStock.setBounds(120, 142, 180, 26);
        frmCecypos.getContentPane().add(sliderStock);

        sliderStock.addChangeListener(e ->
            lblValorStock.setText(String.valueOf(sliderStock.getValue()))
        );

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setIcon(redimensionar(32, 32, "/img/Agregar.png"));
        btnAgregar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAgregar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnAgregar.setBounds(51, 179, 100, 60);
        frmCecypos.getContentPane().add(btnAgregar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setIcon(redimensionar(32, 32, "/img/Actualizar.png"));
        btnActualizar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnActualizar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnActualizar.setBounds(170, 179, 110, 60);
        frmCecypos.getContentPane().add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setIcon(redimensionar(32, 32, "/img/Borrar.png"));
        btnEliminar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnEliminar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnEliminar.setBounds(300, 179, 100, 60);
        frmCecypos.getContentPane().add(btnEliminar);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(23, 260, 450, 170);
        frmCecypos.getContentPane().add(scrollPane);

        table = new JTable();
        modelo = new DefaultTableModel();
        modelo.addColumn("Código");
        modelo.addColumn("Nombre");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        table.setModel(modelo);
        scrollPane.setViewportView(table);

        cargarDatos();

        // Selección de tabla → llena campos
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int fila = table.getSelectedRow();

                txtCodigoBarras.setText(table.getValueAt(fila, 0).toString());
                txtNombre.setText(table.getValueAt(fila, 1).toString());

                int precio = (int) Double.parseDouble(table.getValueAt(fila, 2).toString());
                int stock = Integer.parseInt(table.getValueAt(fila, 3).toString());

                sliderPrecio.setValue(precio);
                sliderStock.setValue(stock);
            }
        });

        // AGREGAR
        btnAgregar.addActionListener(e -> {
            Productos p = new Productos();
            p.setCodigoBarras(txtCodigoBarras.getText());
            p.setNombre(txtNombre.getText());
            p.setPrecioVenta(sliderPrecio.getValue());
            p.setStock(sliderStock.getValue());

            if (new DataProductos().insertarProducto(p)) {
                JOptionPane.showMessageDialog(null, "Guardado");
                cargarDatos();
            }
        });

        // ACTUALIZAR
        btnActualizar.addActionListener(e -> {
            Productos p = new Productos();
            p.setCodigoBarras(txtCodigoBarras.getText());
            p.setNombre(txtNombre.getText());
            p.setPrecioVenta(sliderPrecio.getValue());
            p.setStock(sliderStock.getValue());

            if (new DataProductos().actualizarProducto(p)) {
                JOptionPane.showMessageDialog(null, "Actualizado");
                cargarDatos();
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {
            int fila = table.getSelectedRow();
            if (fila != -1) {
                String codigo = table.getValueAt(fila, 0).toString();

                if (new DataProductos().eliminarProducto(codigo)) {
                    JOptionPane.showMessageDialog(null, "Eliminado");
                    cargarDatos();
                }
            }
        });
    }

    private void cargarDatos() {
        modelo.setRowCount(0);

        List<Productos> lista = new DataProductos().listarProductos();

        for (Productos p : lista) {
            modelo.addRow(new Object[]{
                p.getCodigoBarras(),
                p.getNombre(),
                p.getPrecioVenta(),
                p.getStock()
            });
        }
    }

    // MÉTODO QUE TE FALTABA
    public void mostrar() {
        frmCecypos.setVisible(true);
    }

    public ImageIcon redimensionar(int w, int h, String ruta) {
        ImageIcon icono = new ImageIcon(PantallaProductos.class.getResource(ruta));
        Image imagenOriginal = icono.getImage();
        Image imagenEscalada = imagenOriginal.getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(imagenEscalada);
    }
}