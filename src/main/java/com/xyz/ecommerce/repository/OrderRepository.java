package com.xyz.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xyz.ecommerce.model.Customer;
import com.xyz.ecommerce.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	List<Order> findTop5ByCustomerIdOrderByOrderDateDesc(Customer customerId);

}