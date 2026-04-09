package com.codewithsuji.store.services;

import com.codewithsuji.store.entities.Address;
import com.codewithsuji.store.entities.Product;
import com.codewithsuji.store.entities.User;
import com.codewithsuji.store.repositories.*;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final EntityManager entityManager; //responisble for managing entities using persistent context
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void showEntityStates(){
        var user = User.builder()
                .name("John Doe")
                .email("john.doe@example.com")
                .password("password")
                .build();
        if(entityManager.contains(user)){
            System.out.println("Persistent");
        }
        else System.out.println("Detached/transient");

        userRepository.save(user);

        if(entityManager.contains(user)){
            System.out.println("Persistent");
        }
        else System.out.println("Detached/transient");
    }
    @Transactional
    public void showRelatedEntities(){
        var profile = profileRepository.findById(1L).orElseThrow();
        System.out.println(profile.getUser().getEmail());
    }


    public void fetchAddress(){
       var address =  addressRepository.findById(1L).orElseThrow();
    }

    public void persistRelated(){
        var user = User.builder()
                .name("John Doe")
                .email("john.doe@example.com")
                .password("password")
                .build();

        var address = Address.builder()
                .state("Andhra Pradesh")
                .city("pithapuram")
                .zip("533450")
                .street("mekavari street")
                .build();

         user.addAddress(address);
         userRepository.save(user);

    }

    @Transactional
    public void deleteRelated(){
        var user = userRepository.findById(6L).orElseThrow();
        var address=user.getAddresses().get(0);
        user.removeAddress(address);
        userRepository.save(user);
    }

    @Transactional
    public void createProduct(){
        var product = Product.builder()
                .price(BigDecimal.valueOf(75000))
                .name("frock")
                .description("comfortable")
                .build();
        var category = categoryRepository.findById(1l).orElseThrow();
        product.setCategory(category);
        productRepository.save(product);
    }


    @Transactional
    public void addProductstoWishList(){
        var user = userRepository.findById(6l).orElseThrow();
       productRepository.findAll().forEach(p -> user.addFavoriteProduct(p));
       userRepository.save(user);


    }

    @Transactional
    public void deleteProduct(){
        productRepository.deleteById(1L);
    }


    @Transactional
    public void updateProductPrices(){
        productRepository.updatePriceByCategory(BigDecimal.valueOf(10),(byte)1);
    }

    @Transactional
    public void fetchProducts(){ //fetching products that includes product in their names something LIKE Operator
        var product = new Product();
        product.setName("product");

        var matcher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withIgnorePaths("id","description")
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        var example = Example.of(product,matcher);
        var products = productRepository.findAll(example);
        products.forEach(System.out::println);
    }

    public void fetchProductsByCriteria(){
        var products = productRepository.findProductsByCriteria(null,BigDecimal.valueOf(1),BigDecimal.valueOf(10));
        products.forEach(System.out::println);
    }
    @Transactional
    public void fetchUser(){
       var users = userRepository.findAllWithAddresses();
       users.forEach(u->{
           System.out.println(u);
           u.getAddresses().forEach(System.out::println);
       });
    }

    @Transactional
    public void fetchProfiles(){
        var users = userRepository.findLoyalUsers(2);
        users.forEach( p -> {
            System.out.println(p.getId() + ":" + p.getEmail());

        });

    }


}
