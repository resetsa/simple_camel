package org.powersa.camel.pojo;

import java.math.BigDecimal;

public class EsbPurchaseOrder {

  private String name;
  private BigDecimal price;
  private int amount;

  public EsbPurchaseOrder() {
  }

  public EsbPurchaseOrder(String name, BigDecimal price, int amount) {
    this.name = name;
    this.price = price;
    this.amount = amount;
  }

  public String getName() {
    return name;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public int getAmount() {
    return amount;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public String toString() {
    return "Ordering " + amount + " of " + name + " at total " + price;
  }
}
