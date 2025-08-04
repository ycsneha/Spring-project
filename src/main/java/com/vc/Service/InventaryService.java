package com.vc.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vc.Entity.Product;
import com.vc.Repository.InventoryRepository;

@Service
public class InventaryService {
	
	//service layer needs repository object
	//add repository dependency
	
	@Autowired
 private InventoryRepository repository;
	
	//business logic
	//method to insert data
	
	public Product savedata(Product p) {
	
   Product p1= repository.save(p);
   return p1;
	}
   
   //method to read all the product
   public List<Product> readAllProducts() {
	   List<Product> all=repository.findAll();
	   return  all;
	   
   }
   //method to delete a product
   public void deleteProduct(int id) {
	   repository.deleteById(id);
   }
   //method to update the product
   public Product updateProduct(int pid,Product np) {
	   Optional<Product> temp=repository.findById(pid);
	   if(temp.isPresent()) {
		   Product op=temp.get();
		   op.setPname(np.getPname());
		   op.setPqty(np.getPqty());
		   op.setPprice(np.getPprice());
		   return repository.save(op);
	   }
	   else {
		   throw new RuntimeException("Product not found");
	   }
	   
   }
   }
   
	

	

