package com.example.cassandraapp.config;

import com.datastax.oss.driver.api.core.CqlSession;
import java.net.InetSocketAddress;

public class CassandraConnector {
    private static CqlSession session;

    public static CqlSession getSession() {
        if (session == null) {
            session = CqlSession.builder()
                    .addContactPoint(new InetSocketAddress("127.0.0.1", 9042))
                    .withLocalDatacenter("datacenter1")
                    .withKeyspace("activity_ks")
                    .build();
        }
        return session;
    }

    public static void close() {
        if (session != null) {
            session.close();
        }
    }
}
