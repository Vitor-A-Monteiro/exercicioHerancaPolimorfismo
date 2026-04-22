package aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		
		List<Product> list = new ArrayList<>();

		System.out.println("Enter the first product");
		String name =sc.nextLine();
		
		System.out.print("price: ");
		double price = sc.nextDouble();
		

		System.out.print("Imported?(y/n)?");
		char ch =sc.next().charAt(0);
		

		
		if (ch == 'y') {
			System.out.print("Additional charge: ");
			double customFee=sc.nextDouble();
	list.add(new ImportedProduct(name, price, customFee));	
	
	System.out.println();
	System.out.println("Tag:");
for(Product prod :list) {
System.out.println(prod.priceTag());
}
		}else {
			System.out.print("Date (DD/MM/YYYY): ");
			String dateString = sc.next();
			Date manufactureDate = null;
			try {
				manufactureDate = sdf.parse(dateString);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			list.add(new UsedProduct(name, price, manufactureDate));
			
			System.out.println();
			System.out.println("Pricetag:");
	        for(Product prod :list) {
		System.out.println(prod.priceTag());
		}
		

}
		
		sc.close();
	}

}
