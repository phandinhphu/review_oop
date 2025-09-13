package Controllers;

import java.util.*;

import models.Category;

public class CategoryController {
	private List<Category> listCategory = new ArrayList<Category>();
	
	public CategoryController() {
		listCategory.add(new Category(1, "TV"));
		listCategory.add(new Category(2, "Laptop"));
		listCategory.add(new Category(3, "Noi that"));
	}
	
	public List<Category> getAll() {
		return this.listCategory;
	}
}
