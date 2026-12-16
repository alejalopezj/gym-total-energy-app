package com.gymtotalenergy.conexion.dao;

import com.gymtotalenergy.conexion.ConexionBD;
import com.gymtotalenergy.conexion.modelo.Socio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO {

    // 1. INSERCIÓN (Create)
    public boolean registrarSocio(Socio socio) {
        String sql = "INSERT INTO socios (documento, nombre_completo, correo, telefono, tipo_membresia, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, socio.getDocumento());
            ps.setString(2, socio.getNombreCompleto());
            ps.setString(3, socio.getCorreo());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getTipoMembresia());
            ps.setString(6, socio.getEstado());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al registrar socio: " + e.getMessage());
            return false;
        }
    }

    // 2. CONSULTA (Read)
    public List<Socio> listarSocios() {
        List<Socio> listaSocios = new ArrayList<>();
        String sql = "SELECT * FROM socios";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Socio socio = new Socio();
                socio.setIdSocio(rs.getInt("id_socio"));
                socio.setDocumento(rs.getString("documento"));
                socio.setNombreCompleto(rs.getString("nombre_completo"));
                socio.setCorreo(rs.getString("correo"));
                socio.setTelefono(rs.getString("telefono"));
                socio.setTipoMembresia(rs.getString("tipo_membresia"));
                socio.setEstado(rs.getString("estado"));
                listaSocios.add(socio);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar socios: " + e.getMessage());
        }
        return listaSocios;
    }

    // 3. ACTUALIZACIÓN (Update)
    public boolean actualizarMembresiaSocio(String documento, String nuevaMembresia, String nuevoEstado) {
        String sql = "UPDATE socios SET tipo_membresia = ?, estado = ? WHERE documento = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevaMembresia);
            ps.setString(2, nuevoEstado);
            ps.setString(3, documento);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar socio: " + e.getMessage());
            return false;
        }
    }

    // 4. ELIMINACIÓN (Delete)
    public boolean eliminarSocio(String documento) {
        String sql = "DELETE FROM socios WHERE documento = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, documento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar socio: " + e.getMessage());
            return false;
        }
    }
}
