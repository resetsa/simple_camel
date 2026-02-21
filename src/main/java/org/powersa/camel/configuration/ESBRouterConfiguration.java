package org.powersa.camel.configuration;

import org.apache.camel.Configuration;
import org.apache.camel.PropertyInject;
import org.apache.camel.BindToRegistry;

import org.powersa.camel.datasource.h2Datasource;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import javax.sql.DataSource;

/**
 * Class to configure the Camel application.
 */
@Configuration
public class ESBRouterConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(ESBRouterConfiguration.class);

    @BindToRegistry("dataSource")
    public DataSource dataSource(@PropertyInject("esb.router.datasource.url") String url,
                                @PropertyInject("esb.router.datasource.username") String user,
                                @PropertyInject("esb.router.datasource.password") String password) {
        logger.info("Creating H2 datasource");
        return h2Datasource.setup(url, user, password);
    }
}
