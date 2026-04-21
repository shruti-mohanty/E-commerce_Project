package com.cg.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.entities.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCustomerCustId(Long customerId);
    CartItem findByCustomerCustIdAndProductProdId(Long custId, Long prodId);
}