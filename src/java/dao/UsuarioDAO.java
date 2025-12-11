package com.hibernate.usuarios.dao;

import com.hibernate.usuarios.model.Usuario;
import com.hibernate.usuarios.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la entidad Usuario
 * Implementa operaciones CRUD utilizando Hibernate ORM
 * 
 * @author Giovanni
 * @version 1.0
 */
public class UsuarioDAO {

    /**
     * Crea un nuevo usuario en la base de datos
     * 
     * @param usuario Objeto Usuario a persistir
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean crear(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Iniciar transacción
            transaction = session.beginTransaction();
            
            // Persistir el objeto
            session.persist(usuario);
            
            // Confirmar transacción
            transaction.commit();
            
            System.out.println("✓ Usuario creado: " + usuario.getUsuarioLogin());
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("✗ Error al crear usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Lee/obtiene un usuario por su ID
     * 
     * @param id ID del usuario a buscar
     * @return Usuario encontrado o null si no existe
     */
    public Usuario leer(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Usuario usuario = session.get(Usuario.class, id);
            
            if (usuario != null) {
                System.out.println("✓ Usuario encontrado: " + usuario.getUsuarioLogin());
            } else {
                System.out.println("! Usuario no encontrado con ID: " + id);
            }
            
            return usuario;
            
        } catch (Exception e) {
            System.err.println("✗ Error al leer usuario: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Actualiza los datos de un usuario existente
     * 
     * @param usuario Objeto Usuario con datos actualizados
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean actualizar(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Iniciar transacción
            transaction = session.beginTransaction();
            
            // Actualizar el objeto
            session.merge(usuario);
            
            // Confirmar transacción
            transaction.commit();
            
            System.out.println("✓ Usuario actualizado: " + usuario.getUsuarioLogin());
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("✗ Error al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Elimina un usuario de la base de datos
     * 
     * @param id ID del usuario a eliminar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean eliminar(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Iniciar transacción
            transaction = session.beginTransaction();
            
            // Buscar y eliminar el usuario
            Usuario usuario = session.get(Usuario.class, id);
            if (usuario != null) {
                session.remove(usuario);
                transaction.commit();
                System.out.println("✓ Usuario eliminado: " + usuario.getUsuarioLogin());
                return true;
            } else {
                System.out.println("! Usuario no encontrado para eliminar");
                return false;
            }
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("✗ Error al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Lista todos los usuarios de la base de datos
     * 
     * @return Lista de usuarios
     */
    public List<Usuario> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Crear query HQL para obtener todos los usuarios
            Query<Usuario> query = session.createQuery("FROM Usuario", Usuario.class);
            List<Usuario> usuarios = query.list();
            
            System.out.println("✓ Se encontraron " + usuarios.size() + " usuarios");
            return usuarios;
            
        } catch (Exception e) {
            System.err.println("✗ Error al listar usuarios: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Busca usuarios por nombre (búsqueda parcial)
     * 
     * @param nombre Nombre o parte del nombre a buscar
     * @return Lista de usuarios que coinciden con la búsqueda
     */
    public List<Usuario> buscarPorNombre(String nombre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Query HQL con LIKE para búsqueda parcial
            Query<Usuario> query = session.createQuery(
                "FROM Usuario WHERE nombreCompleto LIKE :nombre", Usuario.class);
            query.setParameter("nombre", "%" + nombre + "%");
            
            List<Usuario> usuarios = query.list();
            System.out.println("✓ Búsqueda encontró " + usuarios.size() + " usuarios");
            
            return usuarios;
            
        } catch (Exception e) {
            System.err.println("✗ Error en búsqueda: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}