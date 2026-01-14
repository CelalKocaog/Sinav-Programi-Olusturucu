package com.mycompany.exam;

import java.sql.*;

public class VeritabaniBaglantisi {
    public static Connection baglan() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/exam_planner";
        String user = "postgres";
        String password = "0";
        return DriverManager.getConnection(url, user, password);
    }
}
