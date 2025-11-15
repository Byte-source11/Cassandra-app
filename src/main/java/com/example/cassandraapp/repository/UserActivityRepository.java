package com.example.cassandraapp.repository;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import java.time.Instant;

public class UserActivityRepository {
    private final CqlSession session;

    public UserActivityRepository(CqlSession session) {
        this.session = session;
    }

    public void logActivity(String userId, String activity) {
        String query = "INSERT INTO activity_log (user_id, activity, timestamp) VALUES (?, ?, ?)";
        session.execute(SimpleStatement.builder(query)
                .addPositionalValue(userId)
                .addPositionalValue(activity)
                .addPositionalValue(Instant.now())
                .build());
        System.out.println("✅ Activity logged for user: " + userId);
    }

    public void getActivities(String userId) {
        String query = "SELECT user_id, activity, timestamp FROM activity_log WHERE user_id = ?";
        session.execute(SimpleStatement.builder(query)
                .addPositionalValue(userId)
                .build())
                .forEach(row -> System.out.printf(
                        "User: %s | Activity: %s | Time: %s%n",
                        row.getString("user_id"),
                        row.getString("activity"),
                        row.getInstant("timestamp")
                ));
    }
}
