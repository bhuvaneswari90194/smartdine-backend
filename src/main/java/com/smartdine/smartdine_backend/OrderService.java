
package com.smartdine.smartdine_backend;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;

@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final DishRepository dishRepository;

    public OrderService(
            CustomerOrderRepository orderRepository,
            DishRepository dishRepository) {
        this.orderRepository = orderRepository;
        this.dishRepository = dishRepository;
    }

    @Transactional
    public CustomerOrder placeOrder(OrderRequest request) {

        if (request.getItems() == null ||
                request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one dish");
        }

        CustomerOrder order = new CustomerOrder();

        order.setCustomerName(request.getCustomerName());
        order.setPhoneNumber(request.getPhoneNumber());
        order.setTableNumber(request.getTableNumber());
        order.setStatus("PLACED");

        BigDecimal total = BigDecimal.ZERO;
        var orderItems = new ArrayList<OrderItem>();

        for (OrderRequest.OrderLine line : request.getItems()) {

            if (line.getQuantity() == null || line.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }

            Dish dish = dishRepository.findById(line.getDishId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Dish not found: " + line.getDishId()));

            BigDecimal unitPrice = dish.getPrice();

            if (unitPrice == null || unitPrice.signum() < 0) {
                throw new IllegalArgumentException("Invalid dish price");
            }

            BigDecimal subtotal = unitPrice.multiply(
                    BigDecimal.valueOf(line.getQuantity())
            );

            OrderItem item = new OrderItem();
            item.setCustomerOrder(order);
            item.setDish(dish);
            item.setQuantity(line.getQuantity());
            item.setUnitPrice(unitPrice);
            item.setSubtotal(subtotal);

            orderItems.add(item);
            total = total.add(subtotal);
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}
