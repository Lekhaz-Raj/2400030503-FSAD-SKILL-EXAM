package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{

SessionFactory factory = new Configuration()
.configure()
.buildSessionFactory();

Session session = factory.openSession();

session.beginTransaction();

Library lib = new Library();

lib.setName("Java Programming");
lib.setDescription("Core Java Book");
lib.setDate(new Date());
lib.setStatus("Available");

session.save(lib);

session.getTransaction().commit();

System.out.println("Record Inserted Successfully");

session.beginTransaction();

Library l = session.get(Library.class,1);

if(l!=null)
{
session.delete(l);
System.out.println("Record Deleted");
}

session.getTransaction().commit();

session.close();
factory.close();

}
}