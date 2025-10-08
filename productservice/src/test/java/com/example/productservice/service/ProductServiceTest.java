package com.example.productservice.service;

import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateProduct() {
        Product input = new Product(null, "Pen", 10.0,100);
        Product saved = new Product(1L,"Pen", 10.0, 100);

        when(repository.save(input)).thenReturn(saved);

        Product result = productService.create(input);

        assertEquals("Pen", result.getName());
        assertEquals(10.0,result.getPrice());
        assertEquals(1L, result.getId());

        verify(repository, times(1)).save(input);
    }

    @Test
    void testGetById_Found(){
        Product input = new Product(1L,"Pen", 10.0,100);
        when(repository.findById(1L)).thenReturn(Optional.of(input));

        Product result = productService.getById(1L);
        assertNotNull(result);
        assertEquals("Pen", result.getName());
    }

    @Test
    void testGetById_NotFound(){
        when(repository.findById(2L)).thenReturn(Optional.empty());

        Exception ex = assertThrows(RuntimeException.class, () -> productService.getById(2L));
        assertEquals("Product with id 2 does not exist", ex.getMessage());
    }

//    To be deleted copied from GPT
//@Test
//void testGetById_Found() {
//    Product product = new Product(1L, "Notebook", 50.0, 20);
//    when(repository.findById(1L)).thenReturn(Optional.of(product));
//
//    Product result = productService.getById(1L);
//
//    assertNotNull(result);
//    assertEquals("Notebook", result.getName());
//}
//
//    @Test
//    void testGetById_NotFound() {
//        when(repository.findById(2L)).thenReturn(Optional.empty());
//
//        Exception ex = assertThrows(RuntimeException.class, () -> productService.getById(2L));
//        assertTrue(ex.getMessage().contains("does not exist"));
//    }
//
//    @Test
//    void testGetAll() {
//        List<Product> mockList = Arrays.asList(
//                new Product(1L, "Book", 100.0, 50),
//                new Product(2L, "Tablet", 500.0, 15)
//        );
//
//        when(repository.findAll()).thenReturn(mockList);
//
//        List<Product> result = productService.getAll();
//        assertEquals(2, result.size());
//    }
//
//    @Test
//    void testUpdateProduct() {
//        Product existing = new Product(1L, "Phone", 1000.0, 10);
//        Product update = new Product(null, "Smartphone", 1200.0, 8);
//
//        when(repository.findById(1L)).thenReturn(Optional.of(existing));
//        when(repository.save(any())).thenReturn(existing);
//
//        Product result = productService.update(1L, update);
//
//        assertEquals("Smartphone", result.getName());
//        assertEquals(1200.0, result.getPrice());
//    }
//
//    @Test
//    void testDeleteProduct() {
//        when(repository.existsById(1L)).thenReturn(true);
//
//        productService.delete(1L);
//        verify(repository).deleteById(1L);
//    }
//
//    @Test
//    void testDeleteProduct_NotFound() {
//        when(repository.existsById(99L)).thenReturn(false);
//
//        Exception ex = assertThrows(RuntimeException.class, () -> productService.delete(99L));
//        assertTrue(ex.getMessage().contains("does not exist"));
//    }
}
