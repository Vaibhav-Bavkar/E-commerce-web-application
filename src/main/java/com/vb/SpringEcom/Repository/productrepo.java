package com.vb.SpringEcom.Repository;

import com.vb.SpringEcom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface productrepo extends JpaRepository<Product,Integer> {
    @Query("SELECT p FROM Product p WHERE "+
    "LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword, '%')) OR "+
    "LOWER(p.discription) LIKE LOWER(CONCAT('%',:keyword, '%')) OR "+
    "LOWER(p.brand) LIKE LOWER(CONCAT('%',:keyword, '%')) OR "+
    "LOWER(p.category) LIKE LOWER(CONCAT('%',:keyword, '%'))")
    List<Product> searchproducts(String keyword);
}
