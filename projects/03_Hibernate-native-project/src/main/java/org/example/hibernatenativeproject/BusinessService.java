package org.example.hibernatenativeproject;

import org.example.hibernatenativeproject.entities.TransactionItem;
import org.hibernate.Transaction;
import org.hibernate.Session;


public class BusinessService {

    public static void recordTransaction(TransactionItem item) {

        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            transaction = session.beginTransaction();
            session.persist(item);
            transaction.commit();
            System.out.println("Record Successfully Recorded");

        } catch (Throwable e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println("Rolled back Successfully");
            }
            throw new RuntimeException("Error Encountered: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
