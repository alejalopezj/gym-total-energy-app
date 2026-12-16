<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gym Total Energy - Socios Registrados (JSP)</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #121212; color: #ffffff; padding: 30px; }
        .contenedor { max-width: 900px; margin: auto; background-color: #1e1e1e; padding: 25px; border-radius: 10px; border-top: 5px solid #ff5722; }
        h2 { color: #ff5722; text-align: center; }
        .mensaje { background-color: #2e7d32; color: white; padding: 10px; border-radius: 5px; text-align: center; margin-bottom: 15px; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #333; }
        th { background-color: #ff5722; color: white; }
        tr:hover { background-color: #2a2a2a; }
        .btn-volver { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #ff5722; color: white; text-decoration: none; border-radius: 5px; font-weight: bold; }
    </style>
</head>
<body>
    <div class="contenedor">
        <h2>SOCIOS REGISTRADOS - GYM TOTAL ENERGY</h2>
        
        <% 
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) { 
        %>
            <div class="mensaje"><%= mensaje %></div>
        <% } %>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Documento</th>
                    <th>Nombre Completo</th>
                    <th>Correo</th>
                    <th>Teléfono</th>
                    <th>Membresía</th>
                    <th>Estado</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<String[]> socios = (List<String[]>) request.getAttribute("listaSocios");
                    if (socios != null && !socios.isEmpty()) {
                        for (String[] s : socios) {
                %>
                <tr>
                    <td><%= s[0] %></td>
                    <td><%= s[1] %></td>
                    <td><%= s[2] %></td>
                    <td><%= s[3] %></td>
                    <td><%= s[4] %></td>
                    <td><%= s[5] %></td>
                    <td><%= s[6] %></td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="7" style="text-align:center;">No hay socios registrados aún.</td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <a href="index.html" class="btn-volver">&larr; Registrar otro socio</a>
    </div>
</body>
</html>
