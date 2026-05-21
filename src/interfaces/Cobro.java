package interfaces;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Toolkit;

public class Cobro {

	public static double totalPagar;

	private JFrame frmCecypos;
	private JTextField textField;

	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {

			public void run() {

				try {

					Cobro window = new Cobro();

					window.frmCecypos.setVisible(true);

				} catch (Exception e) {

					e.printStackTrace();
				}
			}
		});
	}

	public Cobro() {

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
		frmCecypos.setBounds(100, 100, 524, 313);
		frmCecypos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCecypos.getContentPane().setLayout(null);

		JButton btnTransferencia = new JButton("Transferencia");

		btnTransferencia.setIcon(
				redimensionar(32, 32, "/img/Transferencia.png")
		);

		btnTransferencia.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnTransferencia.setHorizontalTextPosition(SwingConstants.CENTER);
		btnTransferencia.setBounds(48, 11, 119, 75);

		frmCecypos.getContentPane().add(btnTransferencia);

		JLabel lblTotalTexto = new JLabel("TOTAL A PAGAR");
		lblTotalTexto.setBounds(212, 97, 120, 14);

		frmCecypos.getContentPane().add(lblTotalTexto);

		JLabel lblTotal = new JLabel("$" + totalPagar);

		lblTotal.setForeground(new Color(255, 0, 0));

		lblTotal.setBounds(245, 122, 100, 14);

		frmCecypos.getContentPane().add(lblTotal);

		JLabel lblMonto = new JLabel("Monto");
		lblMonto.setBounds(156, 159, 46, 14);

		frmCecypos.getContentPane().add(lblMonto);

		textField = new JTextField();
		textField.setBounds(201, 154, 119, 25);

		frmCecypos.getContentPane().add(textField);

		textField.setColumns(10);

		JLabel lblCambio = new JLabel("Cambio:");
		lblCambio.setBounds(156, 203, 60, 14);

		frmCecypos.getContentPane().add(lblCambio);

		JLabel lblResultadoCambio = new JLabel("$0.0");

		lblResultadoCambio.setForeground(new Color(0, 128, 0));

		lblResultadoCambio.setBounds(238, 203, 60, 14);

		frmCecypos.getContentPane().add(lblResultadoCambio);

		JButton btnPagar = new JButton("Pagar");
		btnPagar.setBounds(212, 228, 86, 35);

		frmCecypos.getContentPane().add(btnPagar);

		JButton btnTarjeta = new JButton("Tarjeta");

		btnTarjeta.setIcon(
				redimensionar(32, 32, "/img/Tarjeta.png")
		);

		btnTarjeta.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnTarjeta.setHorizontalTextPosition(SwingConstants.CENTER);
		btnTarjeta.setBounds(212, 11, 99, 75);

		frmCecypos.getContentPane().add(btnTarjeta);

		JButton btnEfectivo = new JButton("Efectivo");

		btnEfectivo.setIcon(
				redimensionar(32, 32, "/img/Efectivo.png")
		);

		btnEfectivo.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnEfectivo.setHorizontalTextPosition(SwingConstants.CENTER);
		btnEfectivo.setBounds(353, 11, 99, 75);

		frmCecypos.getContentPane().add(btnEfectivo);

		btnPagar.addActionListener(e -> {

			try {

				double montoCliente =
						Double.parseDouble(textField.getText());

				if (montoCliente < totalPagar) {

					JOptionPane.showMessageDialog(
							null,
							"Dinero insuficiente"
					);

					return;
				}

				double cambio =
						montoCliente - totalPagar;

				lblResultadoCambio.setText("$" + cambio);

				JOptionPane.showMessageDialog(
						null,
						"Pago realizado correctamente"
				);

			} catch (Exception ex) {

				JOptionPane.showMessageDialog(
						null,
						"Ingresa un monto válido"
				);
			}
		});
	}

	public ImageIcon redimensionar(int w, int h, String ruta) {

		ImageIcon icono =
				new ImageIcon(
						PantallaProductos.class.getResource(ruta)
				);

		Image imagenOriginal = icono.getImage();

		Image imagenEscalada =
				imagenOriginal.getScaledInstance(
						w,
						h,
						Image.SCALE_SMOOTH
				);

		return new ImageIcon(imagenEscalada);
	}
}