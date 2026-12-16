import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/SocioServlet")
public class SocioServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/gym_total_energy";
    private static final String USUARIO = "root";
    private static final String CLAVE = "Trinidad35.";

    private Connection obtenerConexion() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    // Método GET: Consulta todos los socios y los envía a la vista JSP
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<String[]> listaSocios = new ArrayList<>();
        String sql = "SELECT * FROM socios";

        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaSocios.add(new String[]{
                    String.valueOf(rs.getInt("id_socio")),
                    rs.getString("documento"),
                    rs.getString("nombre_completo"),
                    rs.getString("correo"),
                    rs.getString("telefono"),
                    rs.getString("tipo_membresia"),
                    rs.getString("estado")
                });
            }
        } catch (Exception e) {
            request.setAttribute("mensaje", "Error al consultar BD: " + e.getMessage());
        }

        request.setAttribute("listaSocios", listaSocios);
        request.getRequestDispatcher("listaSocios.jsp").forward(request, response);
    }

    // Método POST: Recibe datos del formulario HTML y los inserta en MySQL
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String documento = request.getParameter("documento");
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");
        String membresia = request.getParameter("membresia");

        String sql = "INSERT INTO socios (documento, nombre_completo, correo, telefono, tipo_membresia, estado) VALUES (?, ?, ?, ?, ?, 'Activo')";

        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, documento);
            ps.setString(2, nombre);
            ps.setString(3, correo);
            ps.setString(4, telefono);
            ps.setString(5, membresia);
            ps.executeUpdate();

            request.setAttribute("mensaje", "✅ Socio " + nombre + " registrado exitosamente vía POST.");
        } catch (Exception e) {
            request.setAttribute("mensaje", "❌ Error al registrar socio: " + e.getMessage());
        }

        // Llama a doGet para cargar la tabla actualizada en listaSocios.jsp
        doGet(request, response);
    }
}
