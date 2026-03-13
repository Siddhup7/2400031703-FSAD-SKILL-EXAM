```java
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setName("Laptop Repair");
        s.setDate(new Date());
        s.setStatus("Pending");
        s.setDescription("Screen replacement");

        session.save(s);

        tx.commit();

        System.out.println("Record Inserted");

        session.beginTransaction();

        Query q = session.createQuery(
        "update Service set name=:n,status=:s where id=:i");

        q.setParameter("n","Mobile Repair");
        q.setParameter("s","Completed");
        q.setParameter("i",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Updated Rows: "+result);

        session.close();
        sf.close();
    }
}
```
