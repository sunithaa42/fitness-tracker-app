package com.example.fitnesstracker.service;

import com.example.fitnesstracker.model.BodyMeasurement;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BodyMeasurementService {
    public void saveMeasurement(BodyMeasurement measurement) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            if (measurement.getUser() != null && measurement.getUser().getUserId() != null) {
                User managedUser = session.find(User.class, measurement.getUser().getUserId());
                if (managedUser == null) {
                    throw new RuntimeException("User with userid " + measurement.getUser().getUserId() + " not found.");
                }
                measurement.setUser(managedUser);
            } else {
                throw new RuntimeException("BodyMeasurement must have a valid User.");
            }
            System.out.println("---------------------------------------------");
            System.out.println(measurement.toString());
            session.persist(measurement);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Error saving body measurement: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    public List<BodyMeasurement> getMeasurementsByUser(Long userId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<BodyMeasurement> measurements = new ArrayList<>();
        try {
            measurements = session.createQuery(
                    "FROM BodyMeasurement WHERE user.userId = :userId ORDER BY measurementDate ASC",
                    BodyMeasurement.class)
                    .setParameter("userId", userId)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving body measurements: " + e.getMessage());
        } finally {
            session.close();
        }
        return measurements;
    }
    
    
public static void main( String[] args ) {
    	
    	BodyMeasurementService service = new BodyMeasurementService();
    	
    	User user = new User();
    	user.setUserId(1L);
    	user.setUsername("Alice");
    	BodyMeasurement measurement = new BodyMeasurement();
    	measurement.setHeightCm(165d);
    	Date now = new Date();
    	measurement.setMeasurementDate(LocalDate.now());
    	measurement.setBmi(26d);
    	measurement.setWeightKg(79d);
    	
    	measurement.setUser(user);
    	System.out.println(measurement.toString());
    	service.saveMeasurement(measurement);
    }
	
    // Optional: Add more methods as needed, e.g., updateMeasurement, deleteMeasurement
}
