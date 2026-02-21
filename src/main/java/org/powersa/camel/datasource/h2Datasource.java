package org.powersa.camel.datasource;

import org.h2.jdbcx.JdbcDataSource;
import javax.sql.DataSource;

public class h2Datasource {
 
    public static DataSource setup(String url, String user, String password) {
        JdbcDataSource ds = new JdbcDataSource();
        // The URL format for an in-memory database named "testdb"
        ds.setURL(url); 
        ds.setUser(user); // default user for H2
        ds.setPassword(password); // default password for H2
        return ds;
    }
}
