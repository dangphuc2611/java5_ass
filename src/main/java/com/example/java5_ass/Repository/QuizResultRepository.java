

package com.example.java5_ass.Repository;

import com.example.java5_ass.Entity.QuizResult;
import com.example.java5_ass.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class QuizResultRepository {
    private Session s;

    public QuizResultRepository() {
        s = HibernateUtil.getFACTORY().openSession();
    }

    public List<QuizResult> getAll() {
        return s.createQuery("from QuizResult").list();
    }

    public QuizResult getOne(int id) {
        return s.find(QuizResult.class, id);
    }

    public void add(QuizResult quizResult) {
        try {
            s.getTransaction().begin();
            s.persist(quizResult);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void delete(QuizResult quizResult) {
        try {
            s.getTransaction().begin();
            s.delete(quizResult);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void update(QuizResult quizResult) {
        try {
            s.getTransaction().begin();
            s.merge(quizResult);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println(new QuizResultRepository().getAll());
    }
}

