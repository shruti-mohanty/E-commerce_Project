package com.cg.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entities.CartItem;
import com.cg.entities.Customer;
import com.cg.entities.Order;
import com.cg.entities.OrderProduct;
import com.cg.entities.Product;
import com.cg.repo.CartRepository;
import com.cg.repo.CustomerRepository;
import com.cg.repo.OrderRepository;
import com.cg.repo.ProductRepository;

@Service
public class EcommerceServiceImpl implements EcommerceService {

	@Autowired
	private CartRepository cartRepo;

	@Autowired
	private CustomerRepository customerRepo;

	@Autowired
	private ProductRepository productRepo;

	@Autowired
	private OrderRepository orderRepo;

	@Override
	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	@Override
	public CartItem addToCart(Long custId, Long prodId, Integer qty) {

		Optional<Customer> customerOpt = customerRepo.findById(custId);
		Optional<Product> productOpt = productRepo.findById(prodId);

		if (customerOpt.isEmpty() || productOpt.isEmpty()) {
			throw new RuntimeException("Customer or Product not found");
		}

		Customer customer = customerOpt.get();
		Product product = productOpt.get();

		if (product.getStock() < qty) {
			throw new RuntimeException("Insufficient stock");
		}

		CartItem existingItem = cartRepo.findByCustomerCustIdAndProductProdId(custId, prodId);

		if (existingItem != null) {
			int newQty = existingItem.getQty() + qty;

			if (product.getStock() < newQty) {
				throw new RuntimeException("Stock exceeded");
			}

			existingItem.setQty(newQty);
			return cartRepo.save(existingItem);
		}

		CartItem newItem = new CartItem();
		newItem.setCustomer(customer);
		newItem.setProduct(product);
		newItem.setQty(qty);

		return cartRepo.save(newItem);
	}
	
	
	 @Override
	 public List<CartItem> viewCart(Long custId) {
       return cartRepo.findByCustomerCustId(custId);
	 }

    @Override
    public void removeFromCart(Long cartId) {
        cartRepo.deleteById(cartId);
    }
    
    
    @Override
    public Order placeOrder(Long custId) {

        Customer customer = customerRepo.findById(custId).orElse(null);
        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        List<CartItem> cartItems = cartRepo.findByCustomerCustId(custId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDt(LocalDate.now());
        order.setOrderStatus("PLACED");

        double totalAmount = 0;

        List<OrderProduct> orderProducts = new ArrayList<>();

        for (CartItem item : cartItems) {

            OrderProduct op = new OrderProduct();
            op.setOrder(order);
            op.setProduct(item.getProduct());
            op.setQty(item.getQty());

            totalAmount += item.getProduct().getPrice() * item.getQty();

            orderProducts.add(op);
        }

        order.setOrderProducts(new HashSet<>(orderProducts));
        order.setOrderAmt(totalAmount);

        Order savedOrder = orderRepo.save(order);

        cartRepo.deleteAll(cartItems);

        return savedOrder;
    }
    
    @Override
    public List<Order> getOrdersByCustomer(Long custId) {
        return orderRepo.findByCustomerCustId(custId);
    }
}