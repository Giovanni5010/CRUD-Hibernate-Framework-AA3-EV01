package com.hibernate.usuarios.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * Clase utilitaria para gestionar la SessionFactory de Hibernate
 * Implementa el patrón Singleton para garantizar una única instancia
 * 
 * @author Giovanni
 * @version 1.0
 */
public class HibernateUtil {
    
    private static SessionFactory sessionFactory;

    /**
     * Obtiene la SessionFactory de Hibernate
     * Crea una nueva instancia si no existe (Singleton)
     * 
     * @return SessionFactory configurada
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Cargar configuración desde hibernate.cfg.xml
                Configuration configuration = new Configuration();
                configuration.configure("hibernate.cfg.xml");
                
                // Construir ServiceRegistry
                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();
                
                // Crear SessionFactory
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
                
                System.out.println("✓ SessionFactory creada exitosamente");
                
            } catch (Exception e) {
                System.err.println("✗ Error al crear SessionFactory: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }

    /**
     * Cierra la SessionFactory y libera recursos
     */
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("✓ SessionFactory cerrada");
        }
    }
}