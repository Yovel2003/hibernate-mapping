package com.jspiders.mapping;

import com.jspiders.mapping.dao.CapitalDao;
import com.jspiders.mapping.dao.CountryDao;
import com.jspiders.mapping.dao.StateDao;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
   //	CountryDao.insertcountry(1, "india", "1.4 B", "drapati murmu");
 //   	StateDao.insertState(20, "kerala", "8.5 cr", "malayalam", 1, 300);
    	//CapitalDao.insetCapital(100, "delhi","3 cr" , 1);
  //  	CountryDao.insertcountry(2, "uk", "1.5 b", "sdfgh");
    	//CapitalDao.insetCapital(200, "chennai", "25 m",null);
    StateDao.insertState(10,"tamil nadu", "100 m", "tamil", 1, 200);
    }
}
