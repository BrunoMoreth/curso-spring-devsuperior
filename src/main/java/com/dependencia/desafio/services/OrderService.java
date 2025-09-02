package com.dependencia.desafio.services;

import com.dependencia.desafio.order.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private ShippingService shippingService;

    public double total(Order order) {
        double discount = order.getBasic() * (order.getDiscount() / 100);
        double shipment = shippingService.shipment(order);
        return order.getBasic() - discount + shipment;
    }

    public String displayOrder(Order order) {
        return String.format("Pedido código: %s\nValor total: R$%.2f\n", order.getCode(), this.total(order));
    }
}
