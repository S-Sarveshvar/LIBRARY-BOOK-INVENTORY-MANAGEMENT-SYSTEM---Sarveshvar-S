package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    // @Override
    // public Product addProduct(Product product) {

    //     // // IMPORTANT: detach category if it does NOT exist
    //     // if (product.getCategory() != null &&
    //     //     product.getCategory().getCategoryId() != null) {

    //     //     categoryRepo.findById(product.getCategory().getCategoryId())
    //     //             .ifPresentOrElse(
    //     //                     product::setCategory,
    //     //                     () -> product.setCategory(null)   // 👈 KEY LINE
    //     //             );
    //     // } else {
    //     //     product.setCategory(null);
    //     // }
    //     if (product.getCategory() != null &&
    //         product.getCategory().getCategoryId() != null) {

    //         Long categoryId = product.getCategory().getCategoryId();
    //         Category managedCategory =
    //                 categoryRepo.findById(categoryId).orElse(null);

    //         product.setCategory(managedCategory); // ✅ managed entity only
    //     } else {
    //         product.setCategory(null);
    //     }
    //     return productRepo.save(product);
    // }

        @Override
        public Product addProduct(Product product) {

            if (product.getCategory() != null) {

                // CASE 1: categoryId present → fetch managed entity
                if (product.getCategory().getCategoryId() != null) {

                    Long categoryId = product.getCategory().getCategoryId();
                    Category managedCategory =
                            categoryRepo.findById(categoryId).orElse(null);

                    product.setCategory(managedCategory);
                }

                // CASE 2: only categoryName present → create or fetch by name
                else if (product.getCategory().getCategoryName() != null) {

                    String name = product.getCategory().getCategoryName();

                    Category category =
                            categoryRepo.findByCategoryName(name)
                            .orElseGet(() -> {
                                Category c = new Category();
                                c.setCategoryName(name);
                                return categoryRepo.save(c);
                            });

                    product.setCategory(category);
                }

            } else {
                product.setCategory(null);
            }

            return productRepo.save(product);
        }



    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

   @Override
    public Product updateProduct(Long id, Product product) {

        Product existing = productRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());

        // if (product.getCategory() != null &&
        //     product.getCategory().getCategoryId() != null) {

        //     categoryRepo.findById(product.getCategory().getCategoryId())
        //             .ifPresentOrElse(
        //                     existing::setCategory,
        //                     () -> existing.setCategory(null)
        //             );
        // } else {
        //     existing.setCategory(null);
        // }
        if (product.getCategory() != null &&
            product.getCategory().getCategoryId() != null) {

            Long categoryId = product.getCategory().getCategoryId();
            Category managedCategory =
                    categoryRepo.findById(categoryId).orElse(null);

            existing.setCategory(managedCategory);
        } else {
            existing.setCategory(null);
        }

        return productRepo.save(existing);
    }
    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findProductsByCategoryName(categoryName);
    }

    @Override
    public List<Product> getProductByName(String name) {
        return productRepo.findByProductName(name);
    }
}
