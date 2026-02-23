package org.powersa.camel.bean;

import java.math.BigDecimal;
import org.apache.camel.Header;
import org.powersa.camel.pojo.EsbPurchaseOrder;

/**
 * Бин для обработки и создания заказов на покупку (Purchase Order) в маршрутах
 * Camel.
 * <p>
 * Этот бин предназначен для использования в Apache Camel маршрутах и
 * предоставляет
 * методы для создания тестовых и реальных заказов на основе входных параметров.
 * </p>

 * @author PowerSA Team
 * @version 1.0
 * @since 1.0
 */
public class EsbPurchaseOrderBean {

  /**
   * Создает и возвращает тестовый заказ на покупку на основе переданного
   * идентификатора.
   * <p>
   * Метод предназначен для использования в качестве Camel бина с возможностью
   * извлечения параметров из заголовков сообщения. В текущей реализации
   * возвращает
   * предопределенный тестовый заказ для книги "Camel in Action".
   * </p>
   * 
   * <p>
   * Пример использования в маршруте Camel:
   * </p>
   * 
   * <pre>{@code
   * from("direct:start")
   *     .bean(EsbPurchaseOrderBean.class, "lookup")
   *     .to("mock:result");
   * }</pre>

   * @param id идентификатор заказа, извлекаемый из заголовка сообщения Camel.
   *           Может быть использован в будущем для поиска реальных заказов.
   * @return {@link EsbPurchaseOrder} объект с предустановленными тестовыми
   *         данными:
   *         <ul>
   *         <li>name: "Camel in Action"</li>
   *         <li>amount: 1</li>
   *         <li>price: 69.00</li>
   *         </ul>
   * @see EsbPurchaseOrder
   * @see org.apache.camel.Header
   */
  public EsbPurchaseOrder lookup(@Header("id") String id) {
    EsbPurchaseOrder order = new EsbPurchaseOrder();
    order.setPrice(new BigDecimal("69"));
    order.setAmount(1);
    order.setName("Camel in Action");
    return order;
  }
}