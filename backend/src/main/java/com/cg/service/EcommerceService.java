package com.cg.service;

import java.util.List;

import com.cg.entities.CartItem;
import com.cg.entities.Order;
import com.cg.entities.Product;

public interface EcommerceService {

  CartItem  addToCart(Long custId, Long prodId, Integer qty);
//
    	void removeFromCart(Long cartId);
//
  		List<CartItem> viewCart(Long custId);
//
//    Order createOrder(Long customerId);
//
//    Order cancelOrder(Long orderId);
//
 List<Order> getOrdersByCustomer(Long custId);
  		Order placeOrder(Long custId);
//
//    List<Product> getProductsByOrder(Long orderId);
    
    List<Product> getAllProducts();
}