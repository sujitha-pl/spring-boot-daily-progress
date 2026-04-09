package com.codewithsuji.store.repositories;

import com.codewithsuji.store.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category,Long> {
}
