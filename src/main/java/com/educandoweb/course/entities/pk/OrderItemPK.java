package com.educandoweb.course.entities.pk;

import java.io.Serializable;

import com.educandoweb.course.entities.Order;
import com.educandoweb.course.entities.Product;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * OrderItemPK
 */
public class OrderItemPK implements Serializable {

  private static final long serialVersionUID = 1L;
  @ManyToOne
  @JoinColumn(name = "order_id")
  private Order order;
  @ManyToOne
  @JoinColumn(name = "product_id")
  private Product product;

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (obj.getClass() != getClass()) {
      return false;
    }
    OrderItemPK other = (OrderItemPK) obj;
    if (order == null) {
      if (other.order != null) {
        return false;
      }
    } else if (!order.equals(other.order)) {
      return false;
    }

    if (product == null) {
      if (other.product != null) {
        return false;
      }
    } else if (!product.equals(other.product)) {
      return false;
    }

    return true;
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int res = 1;
    res = prime * res + (order == null ? 0 : order.hashCode());
    res = prime * res + (product == null ? 0 : product.hashCode());
    return res;
  }
}
