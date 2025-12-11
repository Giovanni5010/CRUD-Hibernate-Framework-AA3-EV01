package com.hibernate.usuarios.model;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entidad Usuario mapeada a la tabla 'usuarios' en la base de datos
 * Utiliza JPA annotations para el mapeo objeto-relacional con Hibernate
 * 
 * @author Giovanni
 * @version 1.0
 */
@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable {
    
    /**
     * Identificador único del usuario
     * Generado automáticamente por la base de datos
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private int idUsuario;
    
    /**
     * Login del usuario para acceso al sistema
     */
    @Column(name = "usuario_login", nullable = false, length = 50)
    private String usuarioLogin;
    
    /**
     * Número de documento de identificación
     */
    @Column(name = "numero_documento", length = 20)
    private String numeroDocumento;
    
    /**
     * Nombre completo del usuario
     */
    @Column(name = "nombre_completo", length = 100)
    private String nombreCompleto;
    
    /**
     * Correo electrónico del usuario
     */
    @Column(name = "correo", length = 100)
    private String correo;
    
    /**
     * ID del rol asignado al usuario
     */
    @Column(name = "id_rol")
    private int idRol;

    /**
     * Constructor vacío requerido por JPA
     */
    public Usuario() {
    }

    /**
     * Constructor con parámetros para facilitar la creación de objetos
     */
    public Usuario(String usuarioLogin, String numeroDocumento, String nombreCompleto, String correo, int idRol) {
        this.usuarioLogin = usuarioLogin;
        this.numeroDocumento = numeroDocumento;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.idRol = idRol;
    }

    // Getters y Setters con JavaDoc
    
    /**
     * Obtiene el ID del usuario
     * @return ID del usuario
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el ID del usuario
     * @param idUsuario ID a asignar
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el login del usuario
     * @return Login del usuario
     */
    public String getUsuarioLogin() {
        return usuarioLogin;
    }

    /**
     * Establece el login del usuario
     * @param usuarioLogin Login a asignar
     */
    public void setUsuarioLogin(String usuarioLogin) {
        this.usuarioLogin = usuarioLogin;
    }

    /**
     * Obtiene el número de documento
     * @return Número de documento
     */
    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    /**
     * Establece el número de documento
     * @param numeroDocumento Número a asignar
     */
    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    /**
     * Obtiene el nombre completo
     * @return Nombre completo del usuario
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Establece el nombre completo
     * @param nombreCompleto Nombre a asignar
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene el correo electrónico
     * @return Correo del usuario
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo electrónico
     * @param correo Correo a asignar
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el ID del rol
     * @return ID del rol asignado
     */
    public int getIdRol() {
        return idRol;
    }

    /**
     * Establece el ID del rol
     * @param idRol ID del rol a asignar
     */
    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", usuarioLogin='" + usuarioLogin + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}