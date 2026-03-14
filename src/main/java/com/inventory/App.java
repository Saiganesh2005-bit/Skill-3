package com.inventory;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 1️⃣ Insert 5-8 Products
        session.save(new Product("Laptop","Electronics",50000,10));
        session.save(new Product("Mobile","Electronics",20000,20));
        session.save(new Product("Keyboard","Accessories",1500,40));
        session.save(new Product("Mouse","Accessories",700,60));
        session.save(new Product("Monitor","Electronics",12000,15));
        session.save(new Product("Printer","Office",8000,8));
        session.save(new Product("Scanner","Office",6000,6));

        tx.commit();

        System.out.println("Products inserted successfully\n");

        // 2️⃣ Sorting by price ASC
        System.out.println("Sort by Price ASC");
        List<Product> list1 = session
                .createQuery("FROM Product ORDER BY price ASC", Product.class)
                .getResultList();

        for(Product p : list1)
            System.out.println(p.getName()+" "+p.getPrice());


        // 3️⃣ Sorting by price DESC
        System.out.println("\nSort by Price DESC");

        List<Product> list2 = session
                .createQuery("FROM Product ORDER BY price DESC", Product.class)
                .getResultList();

        for(Product p : list2)
            System.out.println(p.getName()+" "+p.getPrice());


        // 4️⃣ Sort by Quantity (Highest First)
        System.out.println("\nSort by Quantity DESC");

        List<Product> list3 = session
                .createQuery("FROM Product ORDER BY quantity DESC", Product.class)
                .getResultList();

        for(Product p : list3)
            System.out.println(p.getName()+" "+p.getQuantity());


        // 5️⃣ Pagination (First 3 Products)
        System.out.println("\nFirst 3 Products");

        Query<Product> query1 = session.createQuery("FROM Product", Product.class);
        query1.setFirstResult(0);
        query1.setMaxResults(3);

        List<Product> page1 = query1.list();

        for(Product p : page1)
            System.out.println(p.getName());


        // 6️⃣ Pagination (Next 3 Products)
        System.out.println("\nNext 3 Products");

        Query<Product> query2 = session.createQuery("FROM Product", Product.class);
        query2.setFirstResult(3);
        query2.setMaxResults(3);

        List<Product> page2 = query2.list();

        for(Product p : page2)
            System.out.println(p.getName());


        // 7️⃣ Aggregate Function (Total Count)
        Long count = (Long) session
                .createQuery("SELECT COUNT(*) FROM Product")
                .uniqueResult();

        System.out.println("\nTotal Products: "+count);


        // 8️⃣ Count where quantity > 0
        Long count2 = (Long) session
                .createQuery("SELECT COUNT(*) FROM Product WHERE quantity > 0")
                .uniqueResult();

        System.out.println("Products with quantity > 0: "+count2);


        // 9️⃣ Min and Max Price
        Object[] result = (Object[]) session
                .createQuery("SELECT MIN(price), MAX(price) FROM Product")
                .uniqueResult();

        System.out.println("Min Price: "+result[0]);
        System.out.println("Max Price: "+result[1]);


        // 🔟 GROUP BY description
        System.out.println("\nGroup By Description");

        List<Object[]> group = session
                .createQuery("SELECT description, COUNT(*) FROM Product GROUP BY description")
                .list();

        for(Object[] row : group)
            System.out.println(row[0]+" -> "+row[1]);


        // 1️⃣1️⃣ WHERE price range
        System.out.println("\nProducts between price 1000 and 20000");

        List<Product> range = session
                .createQuery("FROM Product WHERE price BETWEEN 1000 AND 20000", Product.class)
                .getResultList();

        for(Product p : range)
            System.out.println(p.getName()+" "+p.getPrice());


        // 1️⃣2️⃣ LIKE Queries

        System.out.println("\nNames starting with 'M'");

        List<Product> start = session
                .createQuery("FROM Product WHERE name LIKE 'M%'", Product.class)
                .getResultList();

        for(Product p : start)
            System.out.println(p.getName());


        System.out.println("\nNames ending with 'r'");

        List<Product> end = session
                .createQuery("FROM Product WHERE name LIKE '%r'", Product.class)
                .getResultList();

        for(Product p : end)
            System.out.println(p.getName());


        System.out.println("\nNames containing 'top'");

        List<Product> contain = session
                .createQuery("FROM Product WHERE name LIKE '%top%'", Product.class)
                .getResultList();

        for(Product p : contain)
            System.out.println(p.getName());


        session.close();
        factory.close();
    }
}