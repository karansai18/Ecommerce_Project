package com.example.securitydemo.Controller;

import com.example.securitydemo.payload.OrderDTO;
import com.example.securitydemo.payload.OrderRequestDTO;
import com.example.securitydemo.payload.StripePaymentDto;
import com.example.securitydemo.service.StripeService;
import com.example.securitydemo.service.OrderService;
import com.example.securitydemo.util.AuthUtil;
// import com.example.securitydemo.payload.OrderDTO;
// import com.example.securitydemo.service.OrderService;
// import com.example.securitydemo.util.AuthUtil;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController
{

    @Autowired
    private OrderService orderService;

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private StripeService stripeService;

    @PostMapping("/order/stripe-client-secret")
    public ResponseEntity<String> createPaymentIntent(@RequestBody StripePaymentDto stripePaymentDto) throws StripeException {
        PaymentIntent paymentIntent = stripeService.paymentIntent(stripePaymentDto);
        return new ResponseEntity<>(paymentIntent.getClientSecret(), HttpStatus.OK);
    }

    @PostMapping("/order/users/payments/{paymentMethod}")
    public ResponseEntity<OrderDTO> orderProducts(@PathVariable String paymentMethod, @RequestBody OrderRequestDTO orderRequestDTO) {
        String emailId = authUtil.loggedInEmail();
        OrderDTO order = orderService.placeOrder
        (
                emailId,
                orderRequestDTO.getAddressId(),
                paymentMethod,
                orderRequestDTO.getPgName(),
                orderRequestDTO.getPgPaymentId(),
                orderRequestDTO.getPgStatus(),
                orderRequestDTO.getPgResponseMessage()
        );
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @GetMapping("/order/users/orders")
    public ResponseEntity<List<OrderDTO>> getUserOrders() {
        String emailId = authUtil.loggedInEmail();
        List<OrderDTO> orders = orderService.getUserOrders(emailId);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @GetMapping("/seller/orders")
    public ResponseEntity<List<OrderDTO>> getSellerOrders() {
        String sellerEmail = authUtil.loggedInEmail();
        List<OrderDTO> orders = orderService.getSellerOrders(sellerEmail);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
}
