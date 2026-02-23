package org.powersa.camel.route;

import org.apache.camel.builder.RouteBuilder;
import org.powersa.camel.processor.printOnConsole;

public class messageRoute extends RouteBuilder {
    public void configure() throws Exception {
        from("direct:messageRoute").
        routeId("messageRoute").
        setProperty("startTime").simple("${date:now:yyyy-MM-dd HH:mm:ss.SSS}").
        setBody().simple("Hello from Camel").
        log("${body}").
        setProperty("endTime").simple("${date:now:yyyy-MM-dd HH:mm:ss.SSS}").
        process(new printOnConsole()).
        to("direct:writeRouteRunInfo");
    }
}