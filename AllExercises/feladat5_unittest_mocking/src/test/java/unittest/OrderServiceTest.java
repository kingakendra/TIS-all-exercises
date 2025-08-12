package unittest;

import org.example.service.OrderService;
import org.example.service.Product;
import org.example.service.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class OrderServiceTest {

    ProductRepository repository;
    OrderService orderService;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(ProductRepository.class);
        orderService = new OrderService(repository);
    }

    @Test
    void testSuccessfulPriceCalculation() {

        Product product = new Product("P1", 150.0);
        when(repository.findById("P1")).thenReturn(Optional.of(product));


        double total = orderService.calculateTotalPrice("P1", 2, 0.0);


        assertEquals(300.0, total);
    }

    @Test
    void testTaxApplication() {
        Product product = new Product("P2", 50.0);
        when(repository.findById("P2")).thenReturn(Optional.of(product));


        double total = orderService.calculateTotalPrice("P2", 4, 0.10);


        // 4 * 50 = 200 → 200 + 10% = 220
        assertEquals(220.0, total);
    }

    @Test
    void testProductNotFoundThrowsException() {

        when(repository.findById("INVALID")).thenReturn(Optional.empty());


        assertThrows(IllegalArgumentException.class, () -> {
            orderService.calculateTotalPrice("INVALID", 1, 0.5);
        });
    }
}
