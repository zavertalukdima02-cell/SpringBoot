package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.service.BasketService;
import org.skypro.skyshop.model.service.StorageService;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProduct_whenProductNotFound_throwsException() {
        UUID id = UUID.randomUUID();

        Mockito.when(storageService.getProductById(id))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(
                NoSuchProductException.class,
                () -> basketService.addProduct(id)
        );
    }

    @Test
    void addProduct_whenProductExists_callsProductBasket() {
        UUID id = UUID.randomUUID();
        Product product = new SimpleProduct("Молоко", 60);

        Mockito.when(storageService.getProductById(id))
                .thenReturn(Optional.of(product));

        basketService.addProduct(id);

        Mockito.verify(productBasket).addProduct(id);
    }

    @Test
    void getUserBasket_whenBasketEmpty_returnsEmptyBasket() {
        Mockito.when(productBasket.getProducts())
                .thenReturn(Collections.emptyMap());

        UserBasket basket = basketService.getUserBasket();

        Assertions.assertTrue(basket.getItems().isEmpty());
        Assertions.assertEquals(0, basket.getTotal());
    }

    @Test
    void getUserBasket_whenBasketHasProducts_returnsCorrectBasket() {
        UUID id = UUID.randomUUID();
        Product milk = new SimpleProduct("Молоко", 50);

        Mockito.when(productBasket.getProducts())
                .thenReturn(Map.of(id, 2));

        Mockito.when(storageService.getProductById(id))
                .thenReturn(Optional.of(milk));

        UserBasket basket = basketService.getUserBasket();

        Assertions.assertEquals(1, basket.getItems().size());
        Assertions.assertEquals(100, basket.getTotal());
    }
}
