package org.powersa.camel.bean;

import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.exception.LiquibaseException;
import liquibase.resource.ClassLoaderResourceAccessor;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import org.apache.camel.Handler;
import org.apache.logging.log4j.jul.Log4jBridgeHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ESBMigration {
    private static final Logger logger = LoggerFactory.getLogger(ESBMigration.class);
    
    private final DataSource dataSource;
    private final String changeLogPath;
    
    public ESBMigration(DataSource dataSource, String changeLogPath) {
        this.dataSource = dataSource;
        this.changeLogPath = changeLogPath;
    }

   static {
        Log4jBridgeHandler.install(true, "", true);
        logger.debug("Log4jBridgeHandler installed successfully");
    }
    
    @Handler
    public void migrate() throws SQLException, LiquibaseException {
        logger.info("Starting Liquibase database migration...");
        
        try (Connection connection = dataSource.getConnection()) {
            // Create Liquibase database connection
            JdbcConnection jdbcConnection = new JdbcConnection(connection);
            Database database = DatabaseFactory.getInstance()
                .findCorrectDatabaseImplementation(jdbcConnection);
            
            // Initialize Liquibase with classpath resource accessor
            Liquibase liquibase = new Liquibase(
                changeLogPath,
                new ClassLoaderResourceAccessor(),
                database
            );
            
            // Run the migration
            liquibase.update("");
            
            logger.info("Liquibase migration completed successfully");
            liquibase.close();
        } catch (Exception e) {
            logger.error("Database migration failed", e);
            throw e;
        }
    }
}
