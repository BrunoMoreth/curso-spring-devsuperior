package com.dependencia.desafio.services;

import com.dependencia.desafio.order.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order) {
        if (order.getBasic() >= 200) {
            return 0.0;
        } else if (order.getBasic() >= 100) {
            return 12.0;
        } else {
            return 20.0;
        }
    }
}
