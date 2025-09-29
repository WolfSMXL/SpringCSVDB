package org.test.mdm.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;
import org.test.mdm.ro.Order;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Component
public class OrderItemProcessor implements ItemProcessor<Order, Order> {

    @Override
    public Order process(final Order order) throws Exception {
        int orderId = order.getOrderId();
        String customerName = order.getCustomerName();
        Date orderDate = order.getOrderDate();
        int amount = order.getAmount();
        boolean vip = false;

        if (amount > 10000) {
            vip = true;
        } else if (amount <= 0) {
            throw new Exception("Wrong amount");
        }

        LocalDate orderDateLocal = LocalDate.ofInstant(orderDate.toInstant(), ZoneId.systemDefault());
        if (orderDateLocal.isAfter(LocalDate.now())) {
            throw new Exception("Date in the future");
        }

        Order transformedOrder = new Order(orderId, customerName, orderDate, amount, vip);

        return transformedOrder;
    }

}
