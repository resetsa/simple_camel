# TODO

Надо сделать:

[x] Подключить БД
[x] Миграции Liquibase
[x] Использовать простой bean
[x] Добавить возможность запуск маршрутов и отладки
[x] Добавить SSLContext (но почему-то не работает с EC ключами, RSA - все штатно)
[] Научиться использовать REST API компонент
[] Научиться тестировать сложные маршруты

## Отладка

Вариантов отладки несколько, самый очевидный конечно, это добавление узлов log в маршруте.  
Но иногда бывает интересно глянуть, какое сообщение пришло в endpoint или, например, вызвать отдельный endpoint по direct uri.  
Для этого можно использовать связку hawtio и jolokia.

- Добавляем зависимости в pom
- Для ставим hawtio, вариантов несколько можно например вот так

    ```cmd
    jbang app install hawtio@hawtio/hawtio
    hawtio
    ```

или в контейнере.

- После качаем нужную версию jolokia, достаем агента, в моем случае jolokia-agent-jvm-javaagent.jar
- Далее устанавливаем переменную MAVEN_OPTS

    ```powershell
    $env:MAVEN_OPTS="-javaagent:c:\tools\study_java\jolokia-agent-jvm-javaagent.jar=port=8778,host=0.0.0.0"
    ```

- Запускаем Camel приложение

```cmd
mvn camel:dev
```

- И настраиваем подключение в hawtio, `http://localhost:8778/jolokia`