package Controllers;

import java.util.*;

import models.Discount;

public class DiscountController {
	private List<Discount> listDiscount = new ArrayList<Discount>();
	
	public DiscountController() {
		listDiscount.add(new Discount(1, "Test1", 10*1d));
		listDiscount.add(new Discount(2, "Test2", 20*1d));
		listDiscount.add(new Discount(3, "Test3", 30*1d));
	}
	
	public List<Discount> getAll() {
		return this.listDiscount;
	}
	
	public Discount findById(int id) {
		try {
			id -= 1;
			Discount discount = listDiscount.get(id);
			if (discount != null) return discount;
			return null;
		} catch (Exception e) {
			return null;
		}
	}
}
