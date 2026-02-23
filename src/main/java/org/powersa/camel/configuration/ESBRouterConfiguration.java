package org.powersa.camel.configuration;

import javax.sql.DataSource;

import org.apache.camel.BeanInject;
import org.apache.camel.BindToRegistry;
import org.apache.camel.Configuration;
import org.apache.camel.PropertyInject;
import org.apache.camel.support.jsse.SSLContextParameters;
import org.powersa.camel.bean.EsbMigration;
import org.powersa.camel.bean.EsbSslContext;
import org.powersa.camel.datasource.h2Datasource;
import org.powersa.camel.processor.printOnConsole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to configure the Camel application.
 */
@Configuration
public class EsbRouterConfiguration {

  private static final Logger logger = LoggerFactory.getLogger(EsbRouterConfiguration.class);

  @BindToRegistry("dataSource")
  public DataSource dataSource(@PropertyInject("esb.datasource.url") String url,
      @PropertyInject("esb.datasource.username") String user,
      @PropertyInject("esb.datasource.password") String password) {
    logger.info("Creating H2 datasource");
    return h2Datasource.setup(url, user, password);
  }

  @BindToRegistry("Migration")
  public EsbMigration esbMigration(@BeanInject("dataSource") DataSource dataSource,
      @PropertyInject("esb.migration.changelog-path") String changeLogPath) {
    return new EsbMigration(dataSource, changeLogPath);
  }

  @BindToRegistry("sslContextParameters")
  public SSLContextParameters EsbSslContext(@PropertyInject("camel.ssl.keystore") String keystorePath,
      @PropertyInject("camel.ssl.keystorePassword") String keystorePassword,
      @PropertyInject("camel.ssl.trustStorePassword") String keyPassword) {
    logger.info("Creating sslContextParameters");
    return EsbSslContext.createServerSSLContext(keystorePath, keystorePassword, keyPassword);
  }

  @BindToRegistry("printOnConsole")
  public printOnConsole printOnConsole() {
    return new printOnConsole();
  }

  @BindToRegistry("EsbPurchaseOrderService")
  public org.powersa.camel.bean.EsbPurchaseOrderBean esbPurchaseOrderBean() {
    return new org.powersa.camel.bean.EsbPurchaseOrderBean();
  }
}
