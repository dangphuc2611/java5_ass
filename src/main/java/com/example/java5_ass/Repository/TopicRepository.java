


package com.example.java5_ass.Repository;
import org.springframework.stereotype.Repository;
import com.example.java5_ass.Entity.Topic;
import com.example.java5_ass.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

@Repository
public class TopicRepository {
    private Session s;

    public TopicRepository() {
        s = HibernateUtil.getFACTORY().openSession();
    }

    public List<Topic> getAll() {
        return s.createQuery("from Topic").list();
    }

    public Topic getOne(int id) {
        return s.find(Topic.class, id);
    }

    public void add(Topic topic) {
        try {
            s.getTransaction().begin();
            s.persist(topic);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void delete(Topic topic) {
        try {
            s.getTransaction().begin();
            s.delete(topic);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void update(Topic topic) {
        try {
            s.getTransaction().begin();
            s.merge(topic);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        System.out.println(new TopicRepository().getAll());
    }
}

