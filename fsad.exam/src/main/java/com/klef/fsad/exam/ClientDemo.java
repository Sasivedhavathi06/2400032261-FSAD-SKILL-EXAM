package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration().configure();
  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction t = session.beginTransaction();

  Delivery d = new Delivery(101,"Laptop","12-03-2026","Delivered");

  session.save(d);

  System.out.println("Record Inserted Successfully");
  System.out.println("ID : "+d.id);
  System.out.println("Name : "+d.name);
  System.out.println("Date : "+d.date);
  System.out.println("Status : "+d.status);

  Query q = session.createQuery("delete from Delivery where id=?1");

  q.setParameter(1,101);

  int result = q.executeUpdate();

  if(result>0)
  {
   System.out.println("Record Deleted Successfully");
  }

  t.commit();

  session.close();
  sf.close();

 }
}