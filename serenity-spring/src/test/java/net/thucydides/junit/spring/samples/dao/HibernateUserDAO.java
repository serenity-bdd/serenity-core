package net.thucydides.junit.spring.samples.dao;

import net.thucydides.junit.spring.samples.domain.User;
import org.hibernate.SessionFactory;

import java.util.List;

/**
 * Sample DAO written directly against the Hibernate SessionFactory.
 * (Spring 7 no longer provides HibernateTemplate / the hibernate5 support package.)
 */
public class HibernateUserDAO implements UserDAO {

    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(User user) {
        sessionFactory.getCurrentSession().saveOrUpdate(user);
    }

    @SuppressWarnings("unchecked")
    public List<User> findAll() {
        return (List<User>) sessionFactory.getCurrentSession().createQuery("from User").list();
    }

    public void remove(User user) {
        sessionFactory.getCurrentSession().delete(user);
    }

    public User findById(String id) {
        return (User) sessionFactory.getCurrentSession().load(User.class, id);
    }
}
