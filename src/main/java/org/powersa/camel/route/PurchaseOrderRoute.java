package org.powersa.camel.route;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;

public class PurchaseOrderRoute extends RouteBuilder {
  @Override
  public void configure() throws Exception {
    from("undertow://http://0.0.0.0:8081/order/service")
    .bean("EsbPurchaseOrderService", "lookup")
    .marshal().json(JsonLibrary.Jackson);
    }
  };