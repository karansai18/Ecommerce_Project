package com.example.securitydemo.service;

import com.example.securitydemo.exceptions.APIException;
import com.example.securitydemo.exceptions.ResourceNotFoundException;
import com.example.securitydemo.model.*;
import com.example.securitydemo.payload.AddressDTO;
import com.example.securitydemo.payload.OrderDTO;
import com.example.securitydemo.payload.OrderItemDTO;
import com.example.securitydemo.repositories.*;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    CartRepository cartRepository;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    OrderItemRepository orderItemRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    PaymentRepository paymentRepository;

    @Autowired
    CartService cartService;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    ProductRepository productRepository;

    @Override
    @Transactional
    public OrderDTO placeOrder(String emailId, Long addressId, String paymentMethod, String pgName, String pgPaymentId, String pgStatus, String pgResponseMessage) {
        Cart cart = cartRepository.findCartByEmail(emailId);
        if (cart == null) {
            throw new ResourceNotFoundException("Cart", "email", emailId);
        }

        List<CartItem> cartItems = new ArrayList<>(cart.getCartItems());
        if (cartItems.isEmpty()) {
            throw new APIException("Cart is empty");
        }

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "addressId", addressId));

        Order order = new Order();
        order.setEmail(emailId);
        order.setOrderDate(LocalDate.now());
        order.setTotalAmount(cart.getTotalPrice());
        order.setOrderStatus("Order Accepted !");
        order.setAddress(address);

        Payment payment = new Payment(paymentMethod, pgPaymentId, pgStatus, pgResponseMessage, pgName);
        payment.setOrder(order);
        payment = paymentRepository.save(payment);
        order.setPayment(payment);

        Order savedOrder = orderRepository.save(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setDiscount(cartItem.getDiscount());
            orderItem.setOrderedProductPrice(cartItem.getProductPrice());
            orderItem.setOrder(savedOrder);
            orderItems.add(orderItem);
        }

        orderItems = orderItemRepository.saveAll(orderItems);

        cartItems.forEach(item -> {
            int quantity = item.getQuantity();
            Product product = item.getProduct();

            if (product.getQuantity() < quantity) {
                throw new APIException("Insufficient stock for product: " + product.getProductName());
            }

            // Reduce stock quantity
            product.setQuantity(product.getQuantity() - quantity);

            // Save product back to the database
            productRepository.save(product);

            // Remove items from cart
            cartService.deleteProductFromCart(cart.getCartId(), item.getProduct().getProductId());
        });

        OrderDTO orderDTO = modelMapper.map(savedOrder, OrderDTO.class);
        orderItems.forEach(item -> orderDTO.getOrderItems().add(modelMapper.map(item, OrderItemDTO.class)));

        orderDTO.setAddressId(addressId);

        return orderDTO;
    }

    @Override
    @Transactional
    public List<OrderDTO> getUserOrders(String emailId) {
        List<Order> orders = orderRepository.findByEmailOrderByOrderDateDescOrderIdDesc(emailId);

        return orders.stream().map(order -> {
            OrderDTO orderDTO = modelMapper.map(order, OrderDTO.class);

            List<OrderItemDTO> orderItems = order.getOrderItems().stream()
                    .map(item -> modelMapper.map(item, OrderItemDTO.class))
                    .toList();
            orderDTO.setOrderItems(orderItems);

            if (order.getAddress() != null) {
                AddressDTO addressDTO = modelMapper.map(order.getAddress(), AddressDTO.class);
                orderDTO.setAddress(addressDTO);
                orderDTO.setAddressId(order.getAddress().getAddressId());
            }

            return orderDTO;
        }).toList();
    }

    @Override
    @Transactional
    public List<OrderDTO> getSellerOrders(String sellerEmail) {
        List<Order> orders = orderRepository.findOrdersBySellerEmail(sellerEmail);

        return orders.stream().map(order -> {
            OrderDTO orderDTO = modelMapper.map(order, OrderDTO.class);

            List<OrderItemDTO> orderItems = order.getOrderItems().stream()
                    .map(item -> modelMapper.map(item, OrderItemDTO.class))
                    .toList();
            orderDTO.setOrderItems(orderItems);

            if (order.getAddress() != null) {
                AddressDTO addressDTO = modelMapper.map(order.getAddress(), AddressDTO.class);
                orderDTO.setAddress(addressDTO);
                orderDTO.setAddressId(order.getAddress().getAddressId());
            }

            return orderDTO;
        }).toList();
    }
}
