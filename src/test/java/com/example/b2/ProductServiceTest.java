package com.example.b2;

import com.example.b2.ProductService.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductService.ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldIncreaseStock_WhenAddingValidQuantity() {
        Product mockProduct = new Product("PROD-01", 50);
        when(productRepository.findById("PROD-01")).thenReturn(Optional.of(mockProduct));

        int newStock = productService.updateStock("PROD-01", 20);

        assertThat(newStock).isEqualTo(70);
        assertThat(mockProduct.getStockQuantity()).isEqualTo(70);
        verify(productRepository, times(1)).save(mockProduct);
    }

    @Test
    void shouldDecreaseStock_WhenSubtractingValidQuantity() {
        Product mockProduct = new Product("PROD-02", 100);
        when(productRepository.findById("PROD-02")).thenReturn(Optional.of(mockProduct));

        int newStock = productService.updateStock("PROD-02", -30);

        assertThat(newStock).isEqualTo(70);
        verify(productRepository, times(1)).save(mockProduct);
    }

    @Test
    void shouldThrowException_WhenResultingStockIsNegative() {
        Product mockProduct = new Product("PROD-03", 10);
        when(productRepository.findById("PROD-03")).thenReturn(Optional.of(mockProduct));

        assertThatThrownBy(() -> productService.updateStock("PROD-03", -15))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");

        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    void shouldThrowException_WhenProductDoesNotExist() {
        when(productRepository.findById("GHOST-99")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateStock("GHOST-99", 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: GHOST-99");

        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldVerifySaveMethodIsCalled_AfterSuccessfulUpdate() {
        Product mockProduct = new Product("PROD-05", 5);
        when(productRepository.findById("PROD-05")).thenReturn(Optional.of(mockProduct));

        productService.updateStock("PROD-05", 5);

        verify(productRepository).save(mockProduct);
    }
}