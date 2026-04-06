package KLU.Hibernate_HQL;

import org.hibernate.Session; 
import org.hibernate.SessionFactory; 
import org.hibernate.Transaction; 
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;


public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Configuration config = new Configuration(); 
        
        config.configure("hibernate.cfg.xml"); 
         
        SessionFactory factory = config.buildSessionFactory(); 
        Session session = factory.openSession(); 
        
        /*Transaction tx = session.beginTransaction(); 
        Product p1=new Product();
        p1.setId(1);
        p1.setName("P1");
        p1.setDescription("Product 1");
        p1.setPrice(100);
        p1.setQuantity(10);
        session.save(p1);
        tx.commit();
        System.out.println("Record Inserted");
        
        Transaction tx2 = session.beginTransaction(); 
        Product p2=new Product();
        p2.setId(2);
        p2.setName("P2");
        p2.setDescription("Product 2");
        p2.setPrice(200);
        p2.setQuantity(20);
        session.save(p2);
        tx2.commit();
        System.out.println("Record Inserted");
        
        Transaction tx3 = session.beginTransaction(); 
        Product p3=new Product();
        p3.setId(3);
        p3.setName("P3");
        p3.setDescription("Product 3");
        p3.setPrice(300);
        p3.setQuantity(30);
        session.save(p3);
        tx3.commit();
        System.out.println("Record Inserted");
        
        Transaction tx4 = session.beginTransaction(); 
        Product p4=new Product();
        p4.setId(4);
        p4.setName("P4");
        p4.setDescription("Product 4");
        p4.setPrice(400);
        p4.setQuantity(40);
        session.save(p4);
        tx4.commit();
        System.out.println("Record Inserted");
        
        
        Product retrieve =session.find(Product.class,1);
        System.out.println("Retrieved"+" "+retrieve.getName());
        
        
        
        Product update= session.find(Product.class,2);
        update.setPrice(201);
        session.save(update);
        Transaction tx5 = session.beginTransaction();
        tx5.commit();
        System.out.println("Updated Successfully"+" "+update.price);
        
        Product delete = session.find(Product.class,3); 
        session.delete(delete); 
        Transaction tx6 = session.beginTransaction(); 
        tx6.commit(); 
        System.out.println("Record Deleted Successfully"); */
        
        
     // ----------- HQL Aggregate Functions -----------

        Query<Long> countQuery = session.createQuery("select count(p) from Product p", Long.class);
        Long total = countQuery.uniqueResult();
        System.out.println("Total Products: " + total);


        Query<Long> countQ = session.createQuery("select count(p) from Product p where p.quantity > 0", Long.class);
        Long available = countQ.uniqueResult();
        System.out.println("Products with quantity > 0: " + available);


        Query<Integer> minQuery = session.createQuery("select min(p.price) from Product p", Integer.class);
        Integer minPrice = minQuery.uniqueResult();
        System.out.println("Minimum Price: " + minPrice);
        

        Query<Integer> maxQuery = session.createQuery("select max(p.price) from Product p", Integer.class);
        Integer maxPrice = maxQuery.uniqueResult();
        System.out.println("Maximum Price: " + maxPrice);


        Query<Object[]> groupQuery = session.createQuery(
                "select p.description, count(p) from Product p group by p.description",
                Object[].class);

        List<Object[]> list = groupQuery.list();

        for(Object[] row : list)
        {
            System.out.println("Description: " + row[0] + " Count: " + row[1]);
        }
         
        session.close();  
        
        
    }
}

