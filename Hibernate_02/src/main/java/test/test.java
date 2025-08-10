package test;
import module.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.time.LocalDate;
import java.sql.Date;

public class test {
    public static void main(String[] args){
        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //Person p1 = new Person("Nguyen Van A", new Date(System.currentTimeMillis()), null);
            //session.save(p1);

            Person p1 = session.find(Person.class, 1);
            Person p2 = session.find(Person.class, 2);
            p1.setSpouse(p2);
            session.saveOrUpdate(p1);

            tr.commit();
            session.close();


        }catch(Exception e){

        }





    }
}
