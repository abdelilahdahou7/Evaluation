package ma.projet.util;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommande;
import ma.projet.classes.Produit;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Classe utilitaire pour gérer la SessionFactory Hibernate
 */
public class HibernateUtil {
    
    private static SessionFactory sessionFactory;
    
    /**
     * Récupère la SessionFactory Hibernate
     * @return SessionFactory configurée
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Charger les propriétés depuis application.properties
                Properties properties = loadProperties();
                
                // Configuration Hibernate
                Configuration configuration = new Configuration();
                
                // Paramètres de connexion
                configuration.setProperty(Environment.DRIVER, properties.getProperty("hibernate.connection.driver_class"));
                configuration.setProperty(Environment.URL, properties.getProperty("hibernate.connection.url"));
                configuration.setProperty(Environment.USER, properties.getProperty("hibernate.connection.username"));
                configuration.setProperty(Environment.PASS, properties.getProperty("hibernate.connection.password"));
                
                // Paramètres Hibernate
                configuration.setProperty(Environment.DIALECT, properties.getProperty("hibernate.dialect"));
                configuration.setProperty(Environment.HBM2DDL_AUTO, properties.getProperty("hibernate.hbm2ddl.auto"));
                configuration.setProperty(Environment.SHOW_SQL, properties.getProperty("hibernate.show_sql"));
                configuration.setProperty(Environment.FORMAT_SQL, properties.getProperty("hibernate.format_sql"));
                
                // Pool de connexions C3P0
                configuration.setProperty(Environment.C3P0_MIN_SIZE, properties.getProperty("hibernate.c3p0.min_size"));
                configuration.setProperty(Environment.C3P0_MAX_SIZE, properties.getProperty("hibernate.c3p0.max_size"));
                configuration.setProperty(Environment.C3P0_TIMEOUT, properties.getProperty("hibernate.c3p0.timeout"));
                configuration.setProperty(Environment.C3P0_MAX_STATEMENTS, properties.getProperty("hibernate.c3p0.max_statements"));
                configuration.setProperty(Environment.C3P0_IDLE_TEST_PERIOD, properties.getProperty("hibernate.c3p0.idle_test_period"));
                
                // Ajouter les classes annotées
                configuration.addAnnotatedClass(Categorie.class);
                configuration.addAnnotatedClass(Produit.class);
                configuration.addAnnotatedClass(Commande.class);
                configuration.addAnnotatedClass(LigneCommande.class);
                
                // Créer le ServiceRegistry
                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();
                
                // Créer la SessionFactory
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
                
                System.out.println("SessionFactory créée avec succès !");
                
            } catch (Exception e) {
                System.err.println("Erreur lors de la création de la SessionFactory : " + e.getMessage());
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
    
    /**
     * Charge les propriétés depuis le fichier application.properties
     * @return Properties chargées
     */
    private static Properties loadProperties() {
        Properties properties = new Properties();
        try {
            // Charger depuis le classpath
            properties.load(HibernateUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties"));
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de application.properties : " + e.getMessage());
            e.printStackTrace();
        }
        return properties;
    }
    
    /**
     * Ferme la SessionFactory
     */
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
