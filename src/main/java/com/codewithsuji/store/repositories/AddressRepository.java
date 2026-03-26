package com.codewithsuji.store.repositories;

import com.codewithsuji.store.entities.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address,Long> {

}
