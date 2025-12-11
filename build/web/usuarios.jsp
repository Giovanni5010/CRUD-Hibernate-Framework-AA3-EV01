<%@page import="java.util.List"%>
<%@page import="com.hibernate.usuarios.model.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lista de Usuarios</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        
        .container {
            max-width: 1000px;
            margin: 0 auto;
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            padding: 40px;
        }
        
        h1 {
            color: #667eea;
            margin-bottom: 30px;
            text-align: center;
        }
        
        .toolbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }
        
        .btn {
            padding: 12px 24px;
            border: none;
            border-radius: 8px;
            text-decoration: none;
            cursor: pointer;
            transition: transform 0.2s, box-shadow 0.2s;
            display: inline-block;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        
        .btn-home {
            background: #6c757d;
            color: white;
        }
        
        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px;
            text-align: left;
        }
        
        td {
            padding: 12px 15px;
            border-bottom: 1px solid #e0e0e0;
        }
        
        tr:hover {
            background: #f8f9fa;
        }
        
        .alert {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .alert-warning {
            background: #fff3cd;
            color: #856404;
            border-left: 4px solid #ffc107;
        }
        
        .btn-delete {
            background: #dc3545;
            color: white;
            padding: 6px 12px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 14px;
        }
        
        .btn-delete:hover {
            background: #c82333;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📊 Gestión de Usuarios con Hibernate</h1>
        <p style="text-align: center; color: #666; margin-bottom: 20px;">
            Framework ORM: Hibernate | Operaciones CRUD completas
        </p>
        
        <div class="toolbar">
            <a href="index.html" class="btn btn-home">🏠 Inicio</a>
            <a href="formulario.jsp" class="btn btn-primary">➕ Nuevo Usuario</a>
        </div>
        
        <h2 style="color: #333; margin-bottom: 15px;">Lista de Usuarios 
            (<%= request.getAttribute("usuarios") != null ? 
                ((List<Usuario>)request.getAttribute("usuarios")).size() : 0 %>)
        </h2>
        
        <%
            List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
            
            if (usuarios == null || usuarios.isEmpty()) {
        %>
            <div class="alert alert-warning">
                ⚠️ No hay usuarios registrados.
            </div>
        <%
            } else {
        %>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Email</th>
                        <th>Edad</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (Usuario usuario : usuarios) {
                    %>
                    <tr>
                        <td><%= usuario.getId() %></td>
                        <td><%= usuario.getNombre() %></td>
                        <td><%= usuario.getEmail() %></td>
                        <td><%= usuario.getEdad() %></td>
                        <td>
                            <a href="usuarios?action=delete&id=<%= usuario.getId() %>" 
                               class="btn-delete"
                               onclick="return confirm('¿Está seguro de eliminar este usuario?')">
                                🗑️ Eliminar
                            </a>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        <%
            }
        %>
        
        <div style="margin-top: 40px; padding: 20px; background: #f8f9fa; border-radius: 10px; border-left: 4px solid #667eea;">
            <h3 style="color: #667eea; margin-bottom: 10px;">🔧 Operaciones CRUD Disponibles</h3>
            <ul style="list-style: none; padding-left: 20px;">
                <li>✓ <strong>CREATE:</strong> POST a /usuarios con parámetros</li>
                <li>✓ <strong>READ:</strong> GET /usuarios?action=view&id=X</li>
                <li>✓ <strong>UPDATE:</strong> POST a /usuarios?action=update</li>
                <li>✓ <strong>DELETE:</strong> GET /usuarios?action=delete&id=X</li>
                <li>✓ <strong>LIST:</strong> GET /usuarios (esta página)</li>
            </ul>
        </div>
        
        <p style="text-align: center; margin-top: 30px; color: #999;">
            Proyecto desarrollado con Hibernate ORM - SENA 2025
        </p>
    </div>
</body>
</html>
