package Controllers;

import java.util.*;

import models.Product;

public class ProductController {
	private CategoryController cc = new CategoryController();
	private List<Product> listProduct = new ArrayList<Product>() {{
		add(new Product(1, "Tivi", 12000000, "New TV", 20, cc.getAll().get(0)));
		add(new Product(2, "Laptop", 12500000, "New Laptop", 14, cc.getAll().get(1)));
		add(new Product(3, "May lanh", 500000, "New May lanh", 25, cc.getAll().get(2)));
		add(new Product(4, "Ban go", 120000, "New Ban go", 10, cc.getAll().get(2)));
	}};
	
	public ProductController() { }
	
	public List<Product> getAll() {
		return this.listProduct;
	}
	
	public Product findById(int id) {
		try {
			id -= 1;
			Product product = listProduct.get(id);
			if (product != null) return product;
			return null;
		} catch (Exception e) {
			return null;
		}
	}
	
	public List<Product> getByPrice(Double price) {
		List<Product> rs = new ArrayList<Product>();
		listProduct.forEach(p -> {
			if (p.getPrice() == price) {
				rs.add(p);
			}
		});
		
		return rs;
	}
	
	public List<Product> getByCategory(int idCategory) {
		List<Product> rs = new ArrayList<Product>();
		listProduct.forEach(p -> {
			if (p.getCategory().getId() == idCategory) {
				rs.add(p);
			}
		});
		
		return rs;
	}
	
	public int getQuantityById(int id) {
		int sum = 0;
		
		for (Product p : listProduct) {
			if (p.getCategory().getId() == id)
				sum += p.getQuantity();
		}
		
		return sum;
	}
}
