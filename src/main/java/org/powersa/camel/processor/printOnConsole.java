package org.powersa.camel.processor;

import org.apache.camel.Processor;
import org.apache.camel.Exchange;

public class printOnConsole implements Processor {
    @Override
    public void process(Exchange exchange) throws Exception {
        String startTime = exchange.getProperty("startTime", String.class);
        String endTime = exchange.getProperty("endTime", String.class);
        System.out.println("Route started at: " + startTime);
        System.out.println("Route ended at: " + endTime);
    }
}
