package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Controllers.*;
import models.*;

public class Main {

	public static void displayMenu() {
		System.out.println("===============Menu=======================");
		System.out.println("1. Hien thi san pham");
		System.out.println("2. Cap nhat san pham");
		System.out.println("3. Hien thi san pham theo gia hoac danh muc");
		System.out.println("4. Tinh tong hang ton kho cua tung danh muc");
		System.out.println("5. Ap dung giam gia cho san pham");
		System.out.println("6. Dat don hang");
		System.out.println("7. Hien thi danh sach don hang");
		System.out.println("0. Exit");
		System.out.println("==========================================");
	}
	
	public static void displayProduct(List<Product> products) {
		products.forEach(p -> {
			System.out.print("Id: " + p.getId());
			System.out.print(", Name: " + p.getName());
			System.out.print(", Price: " + p.getPrice());
			System.out.print(", Quantity: " + p.getQuantity());
			System.out.println(", Description: " + p.getDescription());
		});
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ProductController pc = new ProductController();
		CategoryController cc = new CategoryController();
		DiscountController dc = new DiscountController();
		OrderController oc = new OrderController();

		while (true) {
			displayMenu();
			System.out.println("Nhap lua chon: ");
			int chose = sc.nextInt();

			switch (chose) {
			case 1: {
				displayProduct(pc.getAll());
				break;
			}
			case 2: {
				System.out.println("Nhap id san pham can cap nhat: ");
				int idSelected = sc.nextInt();
				Product product = pc.findById(idSelected);
				if (product == null)
					System.err.println("Khong tim thay san pham");

				System.out.println("Ban muon thay doi san pham: " + product.getName());
				System.out.println("1. Thay doi mo ta");
				System.out.println("2. Thay doi gia");
				int chanceSelected = sc.nextInt();
				sc.nextLine();

				switch (chanceSelected) {
				case 1:
					System.out.println("Nhap mo ta: ");
					String description = sc.nextLine();
					product.setDescription(description);
					break;
				case 2:
					System.out.println("Nhap gia: ");
					Double price = sc.nextDouble();
					product.setPrice(price);
				default:
					break;
				}
				break;
			}
			case 3: {
				System.out.println("1. Theo gia");
				System.out.println("2. Theo danh muc");
				int choseFilter = sc.nextInt();

				switch (choseFilter) {
				case 1:
					System.out.println("Nhap gia: ");
					Double price = sc.nextDouble();

					List<Product> rs = new ArrayList<Product>();

					rs = pc.getByPrice(price);

					if (rs.size() <= 0)
						System.err.println("Khong co san pham voi muc gia: " + price);
					rs.forEach(p -> {
						System.out.print("Id: " + p.getId());
						System.out.print(", Name: " + p.getName());
						System.out.println(", Price: " + p.getPrice());
					});
					break;
				case 2:
					System.out.println("===============Danh muc==============");
					cc.getAll().forEach(c -> {
						System.out.print("Id: " + c.getId());
						System.out.println(", Name: " + c.getName());
					});
					System.out.println("Chon danh muc theo id: ");
					int categorySelected = sc.nextInt();

					rs = pc.getByCategory(categorySelected);

					if (rs.size() <= 0)
						System.err.println("Khong co san pham voi danh muc co id: " + categorySelected);
					rs.forEach(p -> {
						System.out.println("=========================================");
						System.out.println("Id: " + p.getId());
						System.out.println("Name: " + p.getName());
						System.out.println("Category: " + p.getCategory().getName());
						System.out.println("=========================================");
					});
					break;
				default:
					break;
				}
				break;
			}
			case 4: {
				System.out.println("===============Danh muc==============");
				cc.getAll().forEach(c -> {
					System.out.print("Id: " + c.getId());
					System.out.println(", Name: " + c.getName());
				});
				System.out.println("Chon danh muc theo id: ");
				int categorySelected = sc.nextInt();
				
				int sum = pc.getQuantityById(categorySelected);
				
				System.out.println("Tong gia tri hang ton kho la: " + sum);
				break;
			}
			case 5: {
				displayProduct(pc.getAll());
				System.out.println("Nhap id san pham: ");
				int productId = sc.nextInt();
				Product productSelected = pc.findById(productId);
				
				if (productSelected == null) {
					System.err.println("Khong tim thay san pham");
					break;
				}
				
				if (productSelected.getDiscount() != null) {
					System.err.println("San pham da ap ve giam gia");
					break;
				}
				
				System.out.println("Danh sach discount: ");
				dc.getAll().forEach(discount -> {
					System.out.print("Id: " + discount.getId());
					System.out.print(", Name: " + discount.getName());
					System.out.println(", Percentage: " + discount.getPercentage() + "%");
				});
				System.out.println("Nhap id giam gia can apply: ");
				int discountId = sc.nextInt();
				Discount discountSelected = dc.findById(discountId);
				
				if (discountSelected == null) {
					System.err.println("Khong tim thay ve giam gia");
					break;
				}
	
				productSelected.setDiscount(discountSelected);
				System.out.println("Apply thanh cong");
				break;
			}
			case 6: {
				displayProduct(pc.getAll());
				System.out.println("Nhap id san pham: ");
				int productId = sc.nextInt();
				Product productSelected = pc.findById(productId);
				
				if (productSelected == null) {
					System.err.println("Khong tim thay san pham");
					break;
				}
				
				if (productSelected.getQuantity() == 0) {
					System.err.println("San pham het hang");
					break;
				}
				
				System.out.println("Nhap so luong san pham: ");
				int quantity = sc.nextInt();
				
				if (quantity > productSelected.getQuantity()) {
					System.err.println("So luong nhap vuot qua so luong ton kho san pham");
					break;
				}
				
				double totalPrice = oc.add(productSelected, quantity);
				productSelected.setQuantity(productSelected.getQuantity() - quantity);
				
				System.out.println("Tong so tien don hang: " + totalPrice);
				break;
			}
			case 7: {
				System.out.println("==Danh sach don hang: ");
				oc.getAll().forEach(order -> {
					System.out.print("Id: " + order.getId());
					System.out.print(", Product: " + order.getProduct().getName());
					System.out.print(", Price: " + order.getProduct().getPrice());
					System.out.print(", Quantity: " + order.getQuantity());
					System.out.println(", TotalPrice: " + order.getTotalPrice());
				});
				
				break;
			}
			case 0: {
				sc.close();
				System.exit(0);
				break;
			}
			default:
				System.err.print("Co loi xay ra");
			}
		}
	}
}
