package com.codewithsuji.store.repositories;

import com.codewithsuji.store.entities.Product;

import java.math.*;
import java.util.*;

public interface ProductCriteriaRepository {
    List<Product> findProductsByCriteria(String name, BigDecimal minPrice, BigDecimal maxPrice);
}
