package data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import entidades.Productos;

public class DataProductos {

    Conexion cx = new Conexion();

    public boolean insertarProducto(Productos p) {
        try {
            String sql = "INSERT INTO productos (codigo_barras, nombre, precio_venta, stock) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = cx.conectar().prepareStatement(sql);
            ps.setString(1, p.getCodigoBarras());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecioVenta());
            ps.setInt(4, p.getStock());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error insertar: " + e);
            return false;
        }
    }

    public boolean actualizarProducto(Productos p) {
        try {
            String sql = "UPDATE productos SET nombre=?, precio_venta=?, stock=? WHERE codigo_barras=?";
            PreparedStatement ps = cx.conectar().prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecioVenta());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getCodigoBarras());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error actualizar: " + e);
            return false;
        }
    }

    public boolean eliminarProducto(String codigo) {
        try {
            String sql = "DELETE FROM productos WHERE codigo_barras=?";
            PreparedStatement ps = cx.conectar().prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error eliminar: " + e);
            return false;
        }
    }

    public List<Productos> listarProductos() {
        List<Productos> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM productos";
            PreparedStatement ps = cx.conectar().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Productos p = new Productos();
                p.setCodigoBarras(rs.getString("codigo_barras"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecioVenta(rs.getDouble("precio_venta"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error listar: " + e);
        }
        return lista;
    }

    public Productos buscarPorCodigo(String codigo) {
        Productos p = null;

        try {
            String sql = "SELECT * FROM productos WHERE codigo_barras = ?";
            PreparedStatement ps = cx.conectar().prepareStatement(sql);
            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Productos();
                p.setCodigoBarras(rs.getString("codigo_barras"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecioVenta(rs.getDouble("precio_venta"));
                p.setStock(rs.getInt("stock"));
            }

        } catch (Exception e) {
            System.out.println("Error buscar: " + e);
        }

        return p;
    }
}