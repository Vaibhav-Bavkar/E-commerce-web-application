package com.vb.SpringEcom.Service;

import com.vb.SpringEcom.Repository.productrepo;
import com.vb.SpringEcom.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class productservice {


    @Autowired
    private productrepo repo;

    public Product getproductbyID(int id) {
       return repo.findById(id).get();
    }

    public List<Product> getallproducts(){
        return repo.findAll();
    }


    public Product addorupdateproduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

        return repo.save(product);
    }


    public void deleteproduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchproducts(String keyword) {
        return repo.searchproducts(keyword);
    }
}
