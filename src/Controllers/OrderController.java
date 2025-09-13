package Controllers;

import java.util.ArrayList;
import java.util.List;

import models.*;

public class OrderController {
	private List<Order> listOrder = new ArrayList<Order>();

	public OrderController() {
	}

	public List<Order> getAll() {
		return this.listOrder;
	}

	public Double add(Product product, int quantity) {
		Order order = null;
		
		for (Order or : listOrder) {
			if (or.getProduct().getId() == product.getId()) order = or;
		}
		
		if (order != null) {
			this.listOrder.get(order.getId() - 1).setQuantity(order.getQuantity() + quantity);
			
			double newTotalPrice = product.getPrice() * (order.getQuantity());
			this.listOrder.get(order.getId() - 1).setTotalPrice(newTotalPrice);
			
			return newTotalPrice;
		} else {
			this.listOrder.add(new Order(this.listOrder.size() + 1, product, quantity));
		}
		
		return product.getPrice() * quantity;
	}
}
