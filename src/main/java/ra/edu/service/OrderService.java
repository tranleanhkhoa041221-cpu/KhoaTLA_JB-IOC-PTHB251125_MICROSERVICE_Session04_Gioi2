package ra.edu.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import ra.edu.dto.OrderRequestDTO;
import ra.edu.dto.OrderResponseDTO;
import ra.edu.entity.Order;
import ra.edu.exception.ResourceNotFoundException;
import ra.edu.repository.OrderRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    public OrderResponseDTO createOrder(OrderRequestDTO dto) {


        double productPrice = 100.0;
        double totalAmount = productPrice * dto.getQuantity();

        Order order = new Order();
        order.setCustomerId(dto.getCustomerId());
        order.setProductId(dto.getProductId());
        order.setQuantity(dto.getQuantity());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);

        Order saved = orderRepository.save(order);
        return new OrderResponseDTO(saved.getId(), saved.getCustomerId(), saved.getProductId(),
                saved.getOrderDate(), saved.getTotalAmount(), saved.getQuantity());
    }

    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order với ID " + id + " không tồn tại!"));
        return new OrderResponseDTO(order.getId(), order.getCustomerId(), order.getProductId(),
                order.getOrderDate(), order.getTotalAmount(), order.getQuantity());
    }
}
