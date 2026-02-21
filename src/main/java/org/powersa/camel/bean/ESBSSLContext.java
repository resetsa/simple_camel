package org.powersa.camel.bean;

import org.apache.camel.support.jsse.KeyStoreParameters;
import org.apache.camel.support.jsse.SSLContextParameters;
import org.apache.camel.support.jsse.SecureSocketProtocolsParameters;

import java.util.Arrays;

import org.apache.camel.support.jsse.KeyManagersParameters;

public class ESBSSLContext {

    public static SSLContextParameters createServerSSLContext(String keystorePath, String keystorePassword, String keyPassword) {
        // 1. Настройка хранилища ключей (keystore)
        KeyStoreParameters ksp = new KeyStoreParameters();
        ksp.setResource(keystorePath); // путь к файлу
        ksp.setPassword(keystorePassword); // пароль от хранилища
        ksp.setType("PKCS12");

        // 2. Настройка менеджера ключей (key manager)
        KeyManagersParameters kmp = new KeyManagersParameters();
        kmp.setKeyStore(ksp);
        kmp.setKeyPassword(keyPassword); // пароль от приватного ключа

        // 3. Сборка SSLContextParameters
        SSLContextParameters sslParams = new SSLContextParameters();
        sslParams.setKeyManagers(kmp);

        SecureSocketProtocolsParameters protocols = new SecureSocketProtocolsParameters();
        protocols.setSecureSocketProtocol(Arrays.asList("TLSv1.2", "TLSv1.3"));
        sslParams.setSecureSocketProtocols(protocols);

        // (Опционально) настройка truststore, если нужно проверять клиентские сертификаты
        // sslParams.setTrustManagers(...);

        return sslParams;
    }
}