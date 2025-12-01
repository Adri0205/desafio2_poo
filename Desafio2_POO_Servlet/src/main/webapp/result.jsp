<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.*" %>
<%@ page import="empleados.Empleados" %>

<%!

private String esc(Object o) {
if (o == null) return "";
String s = o.toString();
return s.replace("&", "&amp;")
.replace("<", "&lt;")
.replace(">", "&gt;")
.replace("\"", "&quot;")
.replace("'", "&#x27;");
}
%>

<%

    @SuppressWarnings("unchecked")
    List<String> errors = (List<String>) request.getAttribute("errors");
    Empleados emp = (Empleados) request.getAttribute("employee");
%>

<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8"/>
    <title>Resultado - Registro</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 20px;
        }

        h1 {
            text-align: center;
            color: #333;
        }

        h2 {
            text-align: center;
            margin-top: 10px;
        }

        h2.error {
            color: #f44336;
        }

        h2.success {
            color: #4CAF50;
        }

        ul {
            max-width: 400px;
            margin: 20px auto;
            background: #fff;
            padding: 15px;
            border-radius: 8px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            color: #f44336;
        }

        table {
            margin: 20px auto;
            border-collapse: collapse;
            width: 80%;
            background: #fff;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background-color: #f0f0f0;
            color: #333;
        }

        p {
            text-align: center;
            margin-top: 20px;
        }

        a {
            text-decoration: none;
            color: #2196F3;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<h1>Resultado de Registro</h1>

<% if (errors != null && !errors.isEmpty()) { %>
<h2 class="error">Se encontraron errores — no se procesó el registro</h2>
<ul>
    <% for (String e : errors) { %>
    <li><%= esc(e) %></li>
    <% } %>
</ul>
<p><a href="register.html">Volver al formulario</a></p>
<% } else if (emp != null) { %>
<h2 class="success">Registro aceptado</h2>
<table>
    <tr><th>Carnet</th><td><%= esc(emp.getCarnet()) %></td></tr>
    <tr><th>Nombres</th><td><%= esc(emp.getNombres()) %></td></tr>
    <tr><th>Apellidos</th><td><%= esc(emp.getApellidos()) %></td></tr>
    <tr><th>Dirección</th><td><%= esc(emp.getDireccion()) %></td></tr>
    <tr><th>Teléfono</th><td><%= esc(emp.getTelefono()) %></td></tr>
    <tr><th>Correo</th><td><%= esc(emp.getEmail()) %></td></tr>
    <tr><th>Fecha Nacimiento</th><td><%= esc(emp.getFechaNacimiento()) %></td></tr>
</table>
<p><a href="register.html">Registrar otro empleado</a></p>
<% } else { %>
<p>Ningún dato para mostrar. <a href="register.html">Ir al formulario</a></p>
<% } %>
</body>
</html>

