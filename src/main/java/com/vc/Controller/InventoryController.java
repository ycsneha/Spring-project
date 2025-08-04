package com.vc.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vc.Entity.Product;
import com.vc.Service.InventaryService;

@RestController
@RequestMapping("/app")//main url
public class InventoryController {
	//controller needs service dependency
	@Autowired
	private InventaryService service;
	//webservices/rest Api
	//1.webseervice for insert
	
	
	@PostMapping("/insert")//sub url
	public ResponseEntity<Product> saveData(@RequestBody Product p) {
	  Product p1= service.savedata(p);
		return ResponseEntity.ok(p1);
		
		//read all products
		
	
		}
	//webservice for readall products
	@GetMapping("/readall")
	public List<Product> readAllProducts() {
	List<Product> allProducts=service.readAllProducts();
	return allProducts;
}
//	
	//webservice for deleting one product
	@DeleteMapping("/delete/{pid}")
	public void deleteOneProduct(@PathVariable int pid) {
		service.deleteProduct(pid);
	}
	//webservice for updating one product
@PutMapping("/update/{pid}")	
	public Product updateProduct(@PathVariable int pid,@RequestBody Product np) {
		Product updateProduct=service.updateProduct(pid,np);
		return updateProduct;
		
	}
	}


