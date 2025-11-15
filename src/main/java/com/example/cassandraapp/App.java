package com.example.cassandraapp;

import com.example.cassandraapp.config.CassandraConnector;
import com.example.cassandraapp.repository.UserActivityRepository;
import com.datastax.oss.driver.api.core.CqlSession;

public class App {
    public static void main(String[] args) {
        CqlSession session = CassandraConnector.getSession();
        UserActivityRepository repo = new UserActivityRepository(session);

        repo.logActivity("U001", "Login");
        repo.logActivity("U001", "Viewed Orders");

        repo.getActivities("U001");

        CassandraConnector.close();
    }
}
