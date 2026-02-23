package org.powersa.camel.configuration;

import org.apache.camel.Configuration;
import org.apache.camel.PropertyInject;
import org.apache.camel.support.jsse.SSLContextParameters;
import org.apache.camel.BeanInject;
import org.apache.camel.BindToRegistry;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import javax.sql.DataSource;

import org.powersa.camel.datasource.h2Datasource;
import org.powersa.camel.processor.printOnConsole;
import org.powersa.camel.bean.ESBMigration;
import org.powersa.camel.bean.ESBSSLContext;

/**
 * Class to configure the Camel application.
 */
@Configuration
public class ESBRouterConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(ESBRouterConfiguration.class);

    @BindToRegistry("dataSource")
    public DataSource dataSource(@PropertyInject("esb.datasource.url") String url,
                                @PropertyInject("esb.datasource.username") String user,
                                @PropertyInject("esb.datasource.password") String password) {
        logger.info("Creating H2 datasource");
        return h2Datasource.setup(url, user, password);
    }

    @BindToRegistry("Migration")
    public ESBMigration esbMigration(@BeanInject("dataSource") DataSource dataSource,
                                     @PropertyInject("esb.migration.changelog-path") String changeLogPath) {
        return new ESBMigration(dataSource, changeLogPath);
    }

    @BindToRegistry("sslContextParameters")
    public SSLContextParameters ESBSSLContext(@PropertyInject("camel.ssl.keystore") String keystorePath,
                                       @PropertyInject("camel.ssl.keystorePassword") String keystorePassword,
                                       @PropertyInject("camel.ssl.trustStorePassword") String keyPassword
                                    ) {
        logger.info("Creating sslContextParameters");
        return ESBSSLContext.createServerSSLContext(keystorePath, keystorePassword, keyPassword);
    }

    @BindToRegistry("printOnConsole")
    public printOnConsole printOnConsole() {
        return new printOnConsole();
    }
}
