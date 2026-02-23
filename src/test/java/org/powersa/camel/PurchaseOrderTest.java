package org.powersa.camel;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.camel.BindToRegistry;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.test.junit5.CamelTestSupport;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.powersa.camel.bean.EsbPurchaseOrderBean;
import org.powersa.camel.route.PurchaseOrderRoute;

public class PurchaseOrderTest extends CamelTestSupport {

    private static Logger LOG = LoggerFactory.getLogger(PurchaseOrderTest.class);

    @BindToRegistry("EsbPurchaseOrderService")
    private EsbPurchaseOrderBean purchaseOrderBean = new EsbPurchaseOrderBean();

    @Test
    public void testJSON() throws Exception {
        String out = template.requestBody("undertow:http://localhost:8081/order/service?id=123", null, String.class);
        LOG.info("Response from order service: " + out);

        assertNotNull(out);
        assertTrue(out.contains("Camel in Action"));
    }

    @Override
    protected RouteBuilder createRouteBuilder() throws Exception {
        return new PurchaseOrderRoute();
    };
}
