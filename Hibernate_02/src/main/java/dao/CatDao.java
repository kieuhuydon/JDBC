/*
package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class CatDao implements DaoInterface<Cat>{

    @Override
    public List<Cat> selectAll() {
        List<Cat> list = new ArrayList();
        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //thực thi câu lệnh HQL
            String hql = "from Cat";
            Query query = session.createQuery(hql);
            list = query.getResultList();

            tr.commit();
            session.close();

        }catch(Exception e){

        }
        return list;
    }

    @Override
    public Cat selectById(Cat cat) {
        List<Cat> list = new ArrayList();
        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //thực thi câu lệnh HQL
            String hql = "from Cat c where c.id =: id";
            Query query = session.createQuery(hql);
            query.setParameter("id", cat.getId());
            list = query.getResultList();

            tr.commit();
            session.close();

        }catch(Exception e){

        }
       if(list.size() >0){
           return list.get(0);
       }else{
           return null;
       }
    }

    @Override
    public boolean insert(Cat cat) {

        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //thực thi câu lệnh HQL
            session.save(cat);

            tr.commit();
            session.close();
            return true;

        }catch(Exception e){

        }
        return false;

    }

    @Override
    public boolean update(Cat cat) {
        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //thực thi câu lệnh HQL
            session.saveOrUpdate(cat);

            tr.commit();
            session.close();
            return true;

        }catch(Exception e){

        }
        return false;
    }

    @Override
    public boolean delete(Cat cat) {
        try{
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            Transaction tr = session.beginTransaction();
            //thực thi câu lệnh HQL
            session.delete(cat);

            tr.commit();
            session.close();
            return true;

        }catch(Exception e){

        }
        return false;
    }
}
*/
