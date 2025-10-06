package com.example.java5_ass.Repository;

import com.example.java5_ass.Entity.Test;
import com.example.java5_ass.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class TestRepository {
    private Session s;

    public TestRepository() {
        s = HibernateUtil.getFACTORY().openSession();
    }

    public List<Test> getAll(){return s.createQuery("from Test ").list();}



    public static void main(String[] args) {
        System.out.println(new TestRepository().getAll());
    }
}
