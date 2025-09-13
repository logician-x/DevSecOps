package com.ng.main;

import java.sql.*; 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    private static final String SELECT_QUERY = "select deptno,dname,loc from dept";

    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement psmt = null;
        ResultSet rs = null;

        try {
            logger.info("Attempting to establish database connection...");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "tiger");
            logger.info("Database connection established successfully.");

            psmt = con.prepareStatement(SELECT_QUERY);
            logger.debug("PreparedStatement created with query: {}", SELECT_QUERY);

            rs = psmt.executeQuery();
            logger.info("Query executed successfully, processing ResultSet...");

            while (rs.next()) {
                int deptno = rs.getInt(1);
                String dname = rs.getString(2);
                String loc = rs.getString(3);

                logger.debug("Fetched row -> Empno: {}, Name: {}, Job: {}", deptno, dname, loc);
                System.out.println("Empno:: " + deptno + " Name: " + dname + " Job: " + loc);
            }
        } catch (SQLException se) {
            logger.error("SQL Exception occurred: {}", se.getMessage(), se);
        } catch (Exception e) {
            logger.error("Unexpected Exception occurred: {}", e.getMessage(), e);
        } finally {
            try {
                if (rs != null && !rs.isClosed()) {
                    rs.close();
                    logger.trace("ResultSet closed.");
                }
            } catch (Exception e) {
                logger.warn("Failed to close ResultSet.", e);
            }
            try {
                if (psmt != null && !psmt.isClosed()) {
                    psmt.close();
                    logger.trace("PreparedStatement closed.");
                }
            } catch (Exception e) {
                logger.warn("Failed to close PreparedStatement.", e);
            }
            try {
                if (con != null && !con.isClosed()) {
                    con.close();
                    logger.trace("Connection closed.");
                }
            } catch (Exception e) {
                logger.warn("Failed to close Connection.", e);
            }
        }

        logger.info("Application finished.");
    }
}
