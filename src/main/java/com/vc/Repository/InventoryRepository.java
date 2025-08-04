package com.vc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vc.Entity.Product;

@Repository
public interface InventoryRepository extends JpaRepository<Product, Integer> {
	
//as programmer we can write required methods with logic for save,read,update,and delete
	

}
