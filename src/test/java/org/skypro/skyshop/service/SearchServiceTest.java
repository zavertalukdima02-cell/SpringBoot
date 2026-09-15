package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.service.SearchService;
import org.skypro.skyshop.model.service.StorageService;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_whenStorageEmpty_returnsEmptyList() {
        Mockito.when(storageService.getAllProducts())
                .thenReturn(Collections.emptyList());

        Collection<SearchResult> results = searchService.search("молоко");

        Assertions.assertTrue(results.isEmpty());
    }

    @Test
    void search_whenNoMatchingProducts_returnsEmptyList() {
        Product apple = new SimpleProduct("Яблоко", 50);

        Mockito.when(storageService.getAllProducts())
                .thenReturn(List.of(apple));

        Collection<SearchResult> results = searchService.search("молоко");

        Assertions.assertTrue(results.isEmpty());
    }

    @Test
    void search_whenMatchingProductExists_returnsResult() {
        Product milk = new SimpleProduct("Молоко", 60);

        Mockito.when(storageService.getAllProducts())
                .thenReturn(List.of(milk));

        Collection<SearchResult> results = searchService.search("молоко");

        Assertions.assertEquals(1, results.size());

        SearchResult result = results.iterator().next();
        Assertions.assertEquals("Молоко", result.getName());
        Assertions.assertEquals("PRODUCT", result.getContentType());
    }
}
