package service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import org.yearup.service.ProductService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void search_shouldReturnAllProducts_whenNoFilter(){
        //arrange
        Product product = new Product();
        product.setName("Test");
        product.setFeatured(true);
        Product product2 = new Product();
        product2.setName("Test2");
        product2.setFeatured(false);

        when(productRepository.findAll()).thenReturn(List.of(product,product2));


        //act
        List<Product> actual = productService.search(null, null, null, null );


        //assert
        assertEquals(2,actual.size());
    }
    @Test
    void update_shouldUpdateProduct_whenExists(){
        Product existing = new Product();
        existing.setProductId(1);
        existing.setName("Minecraft");
        existing.setStock(10);
        Product updated = new Product();
        updated.setProductId(1);
        updated.setName("Minecraft");
        updated.setStock(50);
        when(productRepository.findById(existing.getProductId())).thenReturn(Optional.of(existing));
        when(productRepository.save(existing)).thenReturn(existing);

        Product actual = productService.update(1,updated);
        assertEquals(50,actual.getStock());

    }

}


