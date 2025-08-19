package javaLearning.CRUDoperations.productcontroller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javaLearning.CRUDoperations.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    private  static final String FILE_PATH = "product.json";
    private ObjectMapper objectMapper = new ObjectMapper();
    @PostMapping("/product")
    public ResponseEntity<List<Product>> createProduct(
            @RequestBody Product product) throws IOException {
        //read a list from file load it
        List<Product> products = readProductFromFile();
        //add the product
        products.add(product);
        //write the products
        writeproductToFile(products);
        //here we can store data permanently
        return new ResponseEntity<>(products, HttpStatus.CREATED);
    }
    //read from file
    private List<Product> readProductFromFile() throws IOException {
        File file = new File(FILE_PATH);
        //check if the file exists.
        if(!file.exists()){
            //prevents the program from throwing an error in case the file does not exist
            return new ArrayList<>();
        }
        return objectMapper.readValue
                (file, new TypeReference<List<Product>>() {
        });
    }
    //write to the file
    public void writeproductToFile(List<Product> products) throws IOException {
        objectMapper.writeValue(new File(FILE_PATH),products);

    }

    //get all items
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() throws IOException {
        //return the products
        List<Product> products = readProductFromFile();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
    //get a single item
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getSingleProduct(
            @PathVariable("id") Long id
    ) throws IOException {
        List<Product> products = readProductFromFile();
        for (Product product:products){
            if(product.getId().equals(id)){
                return new ResponseEntity<>(product,HttpStatus.OK);

            }

        } return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
