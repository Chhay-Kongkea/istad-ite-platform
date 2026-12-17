package kh.edu.istad.platform.order.domain.port.out.message;

import org.springframework.stereotype.Component;


public interface MessagePublisher {

    void publish(String message);
}
