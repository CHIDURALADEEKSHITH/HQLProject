package com.klef.hql;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class HQLDemo 
{
   public static void main(String args[])
   {
	   HQLDemo demo = new HQLDemo();
	   //demo.addProduct();
	   //demo.displayproductscompleteobject();   
	   //demo.updateproductpositionalparams();
	   //demo.deleteproductpositionalparams();
	   //demo.updateproductnamedparams();
	   //demo.deleteproductnamedparams();
	   //demo.aggregatefunctions();
	   //demo.selectpositionalparams();
	   //demo.selectnamedparams();
	   //demo.displayproductspartialobject();     
	   //demo.sortingdemo();
	   //demo.selectlikeopearatordemo();     
	   demo.pagination();
	   
   }
   public void addProduct()
   {
	   Configuration cfg = new Configuration();
	   cfg.configure("hibernate.cfg.xml");
	        
	   SessionFactory sf = cfg.buildSessionFactory();
	        
	   Session session = sf.openSession();
	        
	   Product  p = new Product();   // Transient State
	   p.setId(5);
	   p.setCategory("clothes");
	   p.setName("saree");
	   p.setCost(10000);
	   p.setStock(75);
	        
	   Transaction t = session.beginTransaction();
	        
	   session.persist(p);    // Persistent State
	        
	   t.commit();
	        
	   System.out.println("Product Added Successfully");
	        
	   session.close();  // Detached State
	   sf.close();

   }
   
   
   public void displayproductscompleteobject()
   {
     Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
             
        SessionFactory sf = cfg.buildSessionFactory();
             
        Session session = sf.openSession();
        
        String hql = "from Product"; //where Product is a class name
        
        //sql - select * from product_table
        
        Query<Product> qry=session.createQuery(hql, Product.class);
        List<Product> productlist = qry.getResultList();
        
        System.out.println("Total Products="+productlist.size());
        
        for(Product p:productlist) //
        {
          System.out.println(p.toString());
          
        }
        session.close();
        sf.close();
   }
   
   
   public void updateproductpositionalparams() {
	   
	   Configuration cfg = new Configuration();
       cfg.configure("hibernate.cfg.xml");
            
       SessionFactory sf = cfg.buildSessionFactory();
            
       Session session = sf.openSession();
       
       Transaction t = session.beginTransaction();
       
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter Product ID:");
       int pid =sc.nextInt();
       System.out.println("Enter Product Name:");
       String pname =sc.next();
       System.out.println("Enter Product Stock");
       int pstock = sc.nextInt();
       
       //updating product name & stock based on product id
       String hql = " update Product set name=?1,stock=?2 where id=?3";
       
       MutationQuery qry  = session.createMutationQuery(hql);
       
       qry.setParameter(1,pname);
       qry.setParameter(2,pstock);
       qry.setParameter(3, pid);
       
       int n = qry.executeUpdate(); //n indicates number of records updated
   
       t.commit();
       
       System.out.println(n+"Products updated Successfully");
       
       sc.close();
       session.close();
       sf.close();
   }
   
   
public void deleteproductpositionalparams() {
	
	 Configuration cfg = new Configuration();
     cfg.configure("hibernate.cfg.xml");
          
     SessionFactory sf = cfg.buildSessionFactory();
          
     Session session = sf.openSession();
     
     Transaction t = session.beginTransaction();
     
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter Product Id:");
     int pid =sc.nextInt();
     
     //deleteing product based on product id
    
     String hql ="delete from Product where id=?1";
     
     MutationQuery qry  = session.createMutationQuery(hql);
     qry.setParameter(1, pid);
     
     int n=qry.executeUpdate(); //n indicates number of records deleted
     
     t.commit();
     if(n>0) {
    	 System.out.println(n+"Products Deleted Successfully");
     }else {
    	 System.out.println("Products Id Not Found"); 
     }
 
     
     
     sc.close();
     session.close();
     sf.close();
  }

public void updateproductnamedparams() {
	
	Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
         
    SessionFactory sf = cfg.buildSessionFactory();
         
    Session session = sf.openSession();
    
    Transaction t = session.beginTransaction();
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter Product ID:");
    int pid =sc.nextInt();
    System.out.println("Enter Product Name:");
    String pname =sc.next();
    System.out.println("Enter Product Stock");
    int pstock = sc.nextInt();
    
    // updating product name and stock based on product id
    
    String hql="update Product set name =:v1,stock=:v2 where id=:v3";
    
    MutationQuery qry  = session.createMutationQuery(hql);
    qry.setParameter("v1", pname);
    qry.setParameter("v2", pstock);
    qry.setParameter("v3", pid);
    
    int n= qry.executeUpdate(); //n indicates number of records updated
    
    t.commit();
    System.out.println(n+" Products Updated Successfully");
    
    sc.close();
    session.close();
    sf.close();
  }
public void  deleteproductnamedparams() {
	Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
         
    SessionFactory sf = cfg.buildSessionFactory();
         
    Session session = sf.openSession();
    
    Transaction t = session.beginTransaction();
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter Product ID:");
    int pid =sc.nextInt();
    
    //deleting product based on product id 
    
    String hql = "delete from Product where id=:pid";
    
    MutationQuery qry  = session.createMutationQuery(hql);
    
    qry.setParameter("pid", pid);
    
    int n = qry.executeUpdate(); //n indicates number of records deleted
    
    t.commit();
    if(n>0) {
   	 System.out.println(n+"Products Deleted Successfully");
    }else {
   	 System.out.println("Products Id Not Found"); 
    }
    
    sc.close();
    session.close();
    sf.close();
} 
    public void aggregatefunctions() {
    	
    	Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
             
        SessionFactory sf = cfg.buildSessionFactory();
             
        Session session = sf.openSession();
        
        String hql1 = "select count(*) from Product";
        Query<Long> qry1=session.createQuery(hql1, Long.class);
        Long count =qry1.getSingleResult();
        System.out.println("Total Products="+count);
        
        String hql2 = "select sum(cost) from Product";
        Query<Double> qry2=session.createQuery(hql2, Double.class);
        Double  totalcost =qry2.getSingleResult();
        System.out.println("Sum of all Product Cost="+totalcost);
        
        String hql3 = "select avg(cost) from Product";
        Query<Double> qry3=session.createQuery(hql3, Double.class);
        Double  avgcost =qry3.getSingleResult();
        System.out.println("Average of all Product Cost="+avgcost);
        
        String hql4 = "select min(stock) from Product";
        Query<Integer> qry4=session.createQuery(hql4, Integer.class);
        int  mincost =qry4.getSingleResult();
        System.out.println("Minimum Product Cost="+mincost);
        
        String hql5 = "select max(stock) from Product";
        Query<Integer> qry5  = session.createQuery(hql5, Integer.class);
         Integer  maxcost =qry5.getSingleResult();
        System.out.println("Minimum Product Cost="+maxcost);
    }
    
    public void selectpositionalparams() {
    	

    	Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
             
        SessionFactory sf = cfg.buildSessionFactory();
             
        Session session = sf.openSession();
        
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Product Category");
        String pcategory = sc.next();
        System.out.println("Enter Product Stock");
        int pstock=sc.nextInt();
        
        String hql="from Product where category=?1 and stock>?2";
        
        Query<Product> qry=session.createQuery(hql, Product.class);
        qry.setParameter(1,pcategory);
        qry.setParameter(2, pstock);
        
        List<Product> productlist = qry.getResultList();
        
        System.out.println("Total Products="+productlist.size());
        
        for(Product p:productlist) 
        {
          System.out.println(p.toString());
          
        }
        sc.close();
        session.close();
        sf.close();
        
    }
    
 public void selectnamedparams() {

 	Configuration cfg = new Configuration();
     cfg.configure("hibernate.cfg.xml");
          
     SessionFactory sf = cfg.buildSessionFactory();
          
     Session session = sf.openSession();
     
     Scanner sc =new Scanner(System.in);
     System.out.println("Enter Product Category");
     String pcategory = sc.next();
     System.out.println("Enter Product Stock");
     int pstock=sc.nextInt();
     
     String hql="from Product where category=:v1 and stock>:v2";
     
     Query<Product> qry=session.createQuery(hql, Product.class);
     qry.setParameter("v1",pcategory);
     qry.setParameter("v2", pstock);
     
     List<Product> productlist = qry.getResultList();
     
     System.out.println("Total Products="+productlist.size());
     
     for(Product p:productlist) 
     {
       System.out.println(p.toString());
       
     }
     sc.close();
     session.close();
     sf.close();
 }
 
 public void displayproductspartialobject() {
	 Configuration cfg = new Configuration();
	   cfg.configure("hibernate.cfg.xml");
	        
	   SessionFactory sf = cfg.buildSessionFactory();
	        
	   Session session = sf.openSession();
	   
	   String hql = "select p.id,p.name,p.stock from Product p";//p is alias or object of type product
	   
	   Query<Object[]> qry = session.createQuery(hql,Object[].class);
	   
	   List<Object[]> productlist = qry.getResultList();
	   
	   System.out.println("TotalaProducts="+productlist.size());
	   
	   for(Object[] obj:productlist) {
		   System.out.println("Product ID:"+obj[0]);
		   System.out.println("Product Name:"+obj[1]);
		   System.out.println("Product Name:"+obj[2]);
	   }
	   session.close();
	   sf.close();
 }
 
 public void sortingdemo() {
	 Configuration cfg = new Configuration();
	   cfg.configure("hibernate.cfg.xml");
	        
	   SessionFactory sf = cfg.buildSessionFactory();
	        
	   Session session = sf.openSession();
	   
	   String hql ="from Product order by stock desc limit 1"; //asc or desc
	   
	   //stock is property name and product is class name
	   
	   Query<Product> qry =session.createQuery(hql,Product.class);
      List<Product> productlist = qry.getResultList();
	   
	   System.out.println("TotalaProducts="+productlist.size());
	   
	   for(Product p : productlist) {
		   System.out.println(p.toString());
	      }
	   session.close();
	   sf.close();
	   }
 
 //like and not like operator
 public void selectlikeopearatordemo() {
	   Configuration cfg = new Configuration();
	   cfg.configure("hibernate.cfg.xml");
	        
	   SessionFactory sf = cfg.buildSessionFactory();
	        
	   Session session = sf.openSession();
	   
	   Scanner sc =new Scanner(System.in);
	   System.out.println("Enter Product Name Pattern:");
	   String name_pattern =sc.next();
	   System.out.println("Enter product Cost");
	   double pcost = sc.nextInt();
	   
	  String hql = "from Product p where p.name not like ?1 and p.cost>?2";
	  Query<Product> qry = session.createQuery(hql,Product.class);
	  qry.setParameter(1,"%"+name_pattern);
	  qry.setParameter(2, pcost);
	  
	  List<Product> productlist = qry.getResultList();
	  System.out.println("Total Products="+productlist.size());
	  
	   for(Product p : productlist) {
		   System.out.println(p.toString());
	      }
	   sc.close();
	   session.close();
	   sf.close();
 }
 
 public void pagination() {
	 Configuration cfg = new Configuration();
	   cfg.configure("hibernate.cfg.xml");
	        
	   SessionFactory sf = cfg.buildSessionFactory();
	        
	   Session session = sf.openSession();
	   
	   String hql = "from Product";
	   Query<Product> qry =session.createQuery(hql,Product.class);
	   qry.setFirstResult(1);
	   qry.setMaxResults(2);
	   
	   List<Product> productlist = qry.getResultList();
	   System.out.println("Total Products="+productlist.size());
		  
	   for(Product p : productlist) {
		   System.out.println(p.toString());
	      }

	   session.close();
	   sf.close();
 }
}
