package com.codewithsuji.store.repositories;

import com.codewithsuji.store.dtos.ProductSummary;
import com.codewithsuji.store.dtos.ProductSummaryDto;
import com.codewithsuji.store.entities.Category;
import com.codewithsuji.store.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.*;

public interface ProductRepository extends JpaRepository<Product,Long>,ProductCriteriaRepository {
    List<Product> findByName(String name);
    List<Product> findByNameLike(String name);
    List<Product> findByNameNotLike(String name);
    List<Product> findByNameContaining(String name);


    //SQL or JPQL
   // @Query("select p from Product p join p.category where p.price between :min and :max order by p.name")
    @Procedure("findProductByPrice")
   List<Product> findProducts(BigDecimal min,BigDecimal max);

    @Modifying
    @Query("update Product p set p.price = :newPrice where p.category.id = :categoryId")
    void updatePriceByCategory(BigDecimal newPrice, Byte categoryId);

    @Query("select new com.codewithsuji.store.dtos.ProductSummaryDto(p.id,p.name) from Product p where p.category = :category")
    List<ProductSummaryDto> findByCategory(@Param("category") Category category);

}
