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

}


