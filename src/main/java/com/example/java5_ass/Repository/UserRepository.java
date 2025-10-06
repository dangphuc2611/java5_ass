package com.example.java5_ass.Repository;

import com.example.java5_ass.Entity.User;
import com.example.java5_ass.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class UserRepository {
    private Session s;

    public UserRepository() {
        s = HibernateUtil.getFACTORY().openSession();
    }

    public List<User> getAll() {
       return s.createQuery("from User").list();
    }

    public User getOne(int id) {
        return s.find(User.class, id);
    }

    public void add(User user) {
        try {
            s.getTransaction().begin();
            s.persist(user);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void delete(User user) {
        try {
            s.getTransaction().begin();
            s.delete(user);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void update(User user) {
        try {
            s.getTransaction().begin();
            s.merge(user);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UserRepository().add(User.builder().username("user").email("user123@gmail.com").password("123").role("USER").build());
    }
}

