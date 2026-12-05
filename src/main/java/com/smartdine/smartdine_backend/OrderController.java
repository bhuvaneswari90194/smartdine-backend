
package com.smartdine.smartdine_backend;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "http://localhost:5174",
    "https://smartdine-frontend-gvmy69u8z-bhuvaneswari90194s-projects.vercel.app",
    "https://smartdine-frontend-gamma.vercel.app",
    "https://smartdine-frontend-69c65sgsv-prudhviraj0593s-projects.vercel.app"
})
public class OrderController {

    private final OrderService orderService;
    private final CustomerOrderRepository orderRepository;

    public OrderController(
            OrderService orderService,
            CustomerOrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    // Place a new order
    @PostMapping
    public CustomerOrder placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    // Get all orders
    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get active kitchen orders
    @GetMapping("/kitchen")
    public List<CustomerOrder> getKitchenOrders() {
        return orderRepository.findByStatusIn(
                List.of("PLACED", "ACCEPTED", "PREPARING", "READY")
        );
    }

    // Get orders by status
    @GetMapping("/status/{status}")
    public List<CustomerOrder> getOrdersByStatus(
            @PathVariable String status) {
        return orderRepository.findByStatusIn(List.of(status.toUpperCase()));
    }

    // Get a specific order
    @GetMapping("/{id}")
    public CustomerOrder getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found: " + id));
    }

    // Update order status
    @PutMapping("/{id}/status")
    public CustomerOrder updateOrderStatus(
            @PathVariable Long id,
            @RequestBody StatusRequest request) {

        CustomerOrder order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found: " + id));

        order.setStatus(request.getStatus());

        return orderRepository.save(order);
    }

    public static class StatusRequest {
        private String status;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
