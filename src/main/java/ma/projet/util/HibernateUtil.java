package ma.projet.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;

import java.io.InputStream;
import java.util.Properties;

/**
 * Classe utilitaire pour gérer la SessionFactory Hibernate
 * Implémente le pattern Singleton pour garantir une seule instance
 */
public class HibernateUtil {
    
    private static SessionFactory sessionFactory;
    
    static {
        try {
            // Chargement de la configuration depuis application.properties
            Properties properties = new Properties();
            InputStream inputStream = HibernateUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties");
            
            if (inputStream != null) {
                properties.load(inputStream);
            }
            
            // Configuration Hibernate
            Configuration configuration = new Configuration();
            
            // Ajout des propriétés
            configuration.setProperty("hibernate.connection.driver_class", 
                    properties.getProperty("hibernate.connection.driver_class"));
            configuration.setProperty("hibernate.connection.url", 
                    properties.getProperty("hibernate.connection.url"));
            configuration.setProperty("hibernate.connection.username", 
                    properties.getProperty("hibernate.connection.username"));
            configuration.setProperty("hibernate.connection.password", 
                    properties.getProperty("hibernate.connection.password"));
            configuration.setProperty("hibernate.dialect", 
                    properties.getProperty("hibernate.dialect"));
            configuration.setProperty("hibernate.hbm2ddl.auto", 
                    properties.getProperty("hibernate.hbm2ddl.auto"));
            configuration.setProperty("hibernate.show_sql", 
                    properties.getProperty("hibernate.show_sql"));
            configuration.setProperty("hibernate.format_sql", 
                    properties.getProperty("hibernate.format_sql"));
            
            // Ajout des classes annotées
            configuration.addAnnotatedClass(Projet.class);
            configuration.addAnnotatedClass(Tache.class);
            configuration.addAnnotatedClass(Employe.class);
            configuration.addAnnotatedClass(EmployeTache.class);
            
            // Construction de la SessionFactory
            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties())
                    .build();
            
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            
            System.out.println("SessionFactory créée avec succès!");
            
        } catch (Exception e) {
            System.err.println("Erreur lors de la création de la SessionFactory: " + e.getMessage());
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }
    
    /**
     * Retourne l'instance unique de SessionFactory
     * @return SessionFactory
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    
    /**
     * Ferme la SessionFactory
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("SessionFactory fermée.");
        }
    }
}
