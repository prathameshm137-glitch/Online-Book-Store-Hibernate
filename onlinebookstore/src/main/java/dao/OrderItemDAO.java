package dao;

import entity.OrderItem;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class OrderItemDAO {

    // Save new OrderItem
    public void saveOrderItem(OrderItem item) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(item);
            transaction.commit();
            System.out.println("OrderItem saved successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Get all OrderItems
    public List<OrderItem> getAllOrderItems() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from OrderItem", OrderItem.class).list();
        }
    }

    // Get OrderItem by ID
    public OrderItem getOrderItemById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(OrderItem.class, id);
        }
    }

    // Update OrderItem
    public void updateOrderItem(OrderItem item) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(item);
            transaction.commit();
            System.out.println("OrderItem updated successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Delete OrderItem
    public void deleteOrderItem(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            OrderItem item = session.get(OrderItem.class, id);
            if (item != null) {
                transaction = session.beginTransaction();
                session.delete(item);
                transaction.commit();
                System.out.println("OrderItem deleted successfully!");
            } else {
                System.out.println("OrderItem not found!");
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
