

package com.example.java5_ass.Repository;

import com.example.java5_ass.Entity.Question;
import com.example.java5_ass.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class QuestionRepository {
    private Session s;

    public QuestionRepository() {
        s = HibernateUtil.getFACTORY().openSession();
    }

    public List<Question> getAll() {
        return s.createQuery("from Question").list();
    }

        public List<Question> getQuestionsByTopicId(int topicId) {
            Query<Question> query = s.createQuery("from Question where topic.id = :topicId", Question.class);
            query.setParameter("topicId", topicId);
            return query.list();
        }

    public Question getOne(int id) {
        return s.find(Question.class, id);
    }

    public void add(Question question) {
        try {
            s.getTransaction().begin();
            s.persist(question);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void delete(Question question) {
        try {
            s.getTransaction().begin();
            s.delete(question);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void update(Question question) {
        try {
            s.getTransaction().begin();
            s.merge(question);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println(new QuestionRepository().getAll());
    }
}

