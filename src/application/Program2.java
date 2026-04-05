package application;

import java.util.List;

import model.dao.DaoFactory;
import model.dao.GenericDao;
import model.entities.Department;

public class Program2 {
	public static void main(String[]args) {
		
		
		GenericDao<Department> depDao = DaoFactory.createDepartmentDao();
		/*
		IO.println("========  TEST 1: department insert   ========");
		Department dep = new Department(null, "Automotive");
		depDao.insert(dep);
		IO.println("New: " + dep);*/
		
		
		IO.println("\n========  TEST 2: department update   ========");
		Department dep = new Department(3, "Sports"); // instanciei direto, pois não criei o findById
		depDao.update(dep);
		IO.println(dep);
		IO.println("Update completed");
		
		/*
		IO.println("\n========  TEST 3: department delete   ========");
		depDao.deleteById(5);
		IO.println("Delete completed");*/
		
		IO.println("\n========  TEST 4: department findById   ========");
		dep = depDao.findById(3);
		IO.println(dep);
		
		
		IO.println("\n========  TEST 5: department findAll   ========");
		List<Department> list = depDao.findAll();
		list.forEach(IO::println);
		
	}
}
