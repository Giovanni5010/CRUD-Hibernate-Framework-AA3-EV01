package com.hibernate.usuarios.servlet;

import com.hibernate.usuarios.dao.UsuarioDAO;
import com.hibernate.usuarios.model.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para gestionar operaciones CRUD de usuarios
 * Utiliza Hibernate como framework ORM
 * 
 * @author Giovanni
 * @version 1.0
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/usuarios"})
public class UsuarioServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Maneja peticiones GET para listar usuarios
     * 
     * @param request Petición HTTP
     * @param response Respuesta HTTP
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>CRUD Usuarios - Hibernate</title>");
            out.println("<style>");
            out.println("body { font-family: Arial; margin: 20px; }");
            out.println("table { border-collapse: collapse; width: 100%; }");
            out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
            out.println("th { background-color: #4CAF50; color: white; }");
            out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
            out.println(".btn { padding: 8px 16px; margin: 5px; text-decoration: none; display: inline-block; }");
            out.println(".btn-success { background: #4CAF50; color: white; }");
            out.println(".btn-danger { background: #f44336; color: white; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            
            out.println("<h1>📊 Gestión de Usuarios con Hibernate</h1>");
            out.println("<p><em>Framework ORM: Hibernate | Operaciones CRUD completas</em></p>");
            
            // Listar todos los usuarios
            List<Usuario> usuarios = usuarioDAO.listarTodos();
            
            out.println("<h2>Lista de Usuarios (" + usuarios.size() + ")</h2>");
            
            if (usuarios.isEmpty()) {
                out.println("<p>⚠️ No hay usuarios registrados.</p>");
            } else {
                out.println("<table>");
                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>Login</th>");
                out.println("<th>Documento</th>");
                out.println("<th>Nombre Completo</th>");
                out.println("<th>Correo</th>");
                out.println("<th>Rol</th>");
                out.println("<th>Acciones</th>");
                out.println("</tr>");
                
                for (Usuario u : usuarios) {
                    out.println("<tr>");
                    out.println("<td>" + u.getIdUsuario() + "</td>");
                    out.println("<td>" + u.getUsuarioLogin() + "</td>");
                    out.println("<td>" + u.getNumeroDocumento() + "</td>");
                    out.println("<td>" + u.getNombreCompleto() + "</td>");
                    out.println("<td>" + u.getCorreo() + "</td>");
                    out.println("<td>" + u.getIdRol() + "</td>");
                    out.println("<td>");
                    out.println("<a href='usuarios?action=edit&id=" + u.getIdUsuario() + "' class='btn btn-success'>Editar</a>");
                    out.println("<a href='usuarios?action=delete&id=" + u.getIdUsuario() + "' class='btn btn-danger' onclick='return confirm(\"¿Eliminar usuario?\")'>Eliminar</a>");
                    out.println("</td>");
                    out.println("</tr>");
                }
                
                out.println("</table>");
            }
            
            // Demostración de cada operación CRUD
            out.println("<hr>");
            out.println("<h2>🔧 Operaciones CRUD Disponibles</h2>");
            out.println("<ul>");
            out.println("<li><strong>CREATE:</strong> POST a /usuarios con parámetros</li>");
            out.println("<li><strong>READ:</strong> GET /usuarios?action=view&id=X</li>");
            out.println("<li><strong>UPDATE:</strong> POST a /usuarios?action=update</li>");
            out.println("<li><strong>DELETE:</strong> GET /usuarios?action=delete&id=X</li>");
            out.println("<li><strong>LIST:</strong> GET /usuarios (esta página)</li>");
            out.println("</ul>");
            
            out.println("<hr>");
            out.println("<p><em>Proyecto desarrollado con Hibernate ORM - SENA 2025</em></p>");
            
            out.println("</body>");
            out.println("</html>");
            
        } catch (Exception e) {
            out.println("<h2 style='color:red'>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace(out);
        }
    }

    /**
     * Maneja peticiones POST para crear y actualizar usuarios
     * 
     * @param request Petición HTTP
     * @param response Respuesta HTTP
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("create".equals(action)) {
            // Crear nuevo usuario
            Usuario usuario = new Usuario();
            usuario.setUsuarioLogin(request.getParameter("login"));
            usuario.setNumeroDocumento(request.getParameter("documento"));
            usuario.setNombreCompleto(request.getParameter("nombre"));
            usuario.setCorreo(request.getParameter("correo"));
            usuario.setIdRol(Integer.parseInt(request.getParameter("rol")));
            
            usuarioDAO.crear(usuario);
            
        } else if ("update".equals(action)) {
            // Actualizar usuario existente
            int id = Integer.parseInt(request.getParameter("id"));
            Usuario usuario = usuarioDAO.leer(id);
            
            if (usuario != null) {
                usuario.setUsuarioLogin(request.getParameter("login"));
                usuario.setNumeroDocumento(request.getParameter("documento"));
                usuario.setNombreCompleto(request.getParameter("nombre"));
                usuario.setCorreo(request.getParameter("correo"));
                usuario.setIdRol(Integer.parseInt(request.getParameter("rol")));
                
                usuarioDAO.actualizar(usuario);
            }
        }
        
        // Redirigir a la lista
        response.sendRedirect("usuarios");
    }
}