package application;

import java.util.List;
import java.util.Scanner;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SellerDao sellerDao = DaoFactory.createSellerDao();
		
		IO.println("==== TEST 1: seller findById ====");
		
		Seller seller = sellerDao.findById(3);
		
		IO.println(seller);
		
		IO.println("\n ==== TEST 2: seller findByDepartment ====");
		Department department = new Department(2, null);
		List<Seller> list = sellerDao.findByDepartment(department);
		
		list.forEach(IO::println);
		
		IO.println("\n ==== TEST 3: seller findAll ====");
		list = sellerDao.findAll();
		
		list.forEach(IO::println);
		
		/*IO.println("\n ==== TEST 4: seller inset ====");
		Seller newSeller = new Seller(null, "Greg", "greg@gmail.com", LocalDate.now(), 4000.0, department);
		sellerDao.insert(newSeller);
		IO.println("Inserted! New id = " + newSeller.getId()); */
		
		IO.println("\n ==== TEST 5: seller update ====");
		seller = sellerDao.findById(1);
		seller.setName("Martha Waine");
		seller.setEmail("martha@gmail.com");
		sellerDao.update(seller);
		
		IO.println("Update completed");
	
		IO.println("\n ==== TEST 6: seller delete ====");
		IO.print("Enter id for delete test: ");
		int id = sc.nextInt();
		sellerDao.deleteById(id);
		
		IO.println("Delete completed");
		
		sc.close();
	}
}
