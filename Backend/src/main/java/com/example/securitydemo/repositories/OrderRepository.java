package com.example.securitydemo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.securitydemo.model.Order;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
	@EntityGraph(attributePaths = {"orderItems", "orderItems.product", "payment", "address"})
	List<Order> findByEmailOrderByOrderDateDescOrderIdDesc(String email);

	@Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o")
	Double getTotalRevenue();

	@EntityGraph(attributePaths = {"orderItems", "orderItems.product", "payment", "address"})
	@Query("SELECT DISTINCT o FROM Order o " +
	       "JOIN o.orderItems oi " +
	       "JOIN oi.product p " +
	       "WHERE p.user.email = :sellerEmail " +
	       "ORDER BY o.orderDate DESC, o.orderId DESC")
	List<Order> findOrdersBySellerEmail(String sellerEmail);

}