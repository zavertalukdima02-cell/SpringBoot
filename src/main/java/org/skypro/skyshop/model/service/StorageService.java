package org.skypro.skyshop.model.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.*;

import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;

@Service
public class StorageService {
    private final Map<UUID, Product> products = new HashMap<>();
    private final Map<UUID, Article> articles = new HashMap<>();

    public StorageService() {
        addTestData();
    }

    private void addTestData() {
        Product milk = new SimpleProduct("Молоко", 60);
        Product apple = new SimpleProduct("Яблоко", 50);

        products.put(milk.getId(), milk);
        products.put(apple.getId(), apple);

        articles.put(UUID.randomUUID(),
                new Article("Польза яблок", "Яблоки полезны для здоровья"));
        articles.put(UUID.randomUUID(),
                new Article("Как выбрать молоко", "Советы по выбору молока"));
    }


    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

}