package com.example.MediNest.mapper;

import com.example.MediNest.entity.Product;
import com.example.MediNest.model.ProductModel;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-09T14:42:35-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.1 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product productModelToProduct(ProductModel productModel) {
        if ( productModel == null ) {
            return null;
        }

        Product product = new Product();

        product.setProductName( productModel.getProductName() );
        product.setProductDescription( productModel.getProductDescription() );
        product.setProductPrice( productModel.getProductPrice() );
        product.setProductRating( productModel.getProductRating() );

        return product;
    }

    @Override
    public ProductModel productToProductModel(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductModel productModel = new ProductModel();

        productModel.setProductName( product.getProductName() );
        productModel.setProductDescription( product.getProductDescription() );
        productModel.setProductPrice( product.getProductPrice() );
        productModel.setProductRating( product.getProductRating() );

        return productModel;
    }

    @Override
    public List<ProductModel> productListToProductModelList(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductModel> list = new ArrayList<ProductModel>( products.size() );
        for ( Product product : products ) {
            list.add( productToProductModel( product ) );
        }

        return list;
    }

    @Override
    public Product updateProductModel(ProductModel productModel, Product productById) {
        if ( productModel == null ) {
            return productById;
        }

        productById.setProductName( productModel.getProductName() );
        productById.setProductDescription( productModel.getProductDescription() );
        productById.setProductPrice( productModel.getProductPrice() );
        productById.setProductRating( productModel.getProductRating() );

        return productById;
    }
}
