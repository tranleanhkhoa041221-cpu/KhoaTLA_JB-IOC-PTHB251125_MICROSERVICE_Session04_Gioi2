package ra.edu.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderRequestDTO {

    private Long customerId;
    private Long productId;

    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;
}
