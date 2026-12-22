package com.codegnan.app.javawebapp06.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class SignupPageServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String firstName = req.getParameter("firstname");
        String lastName = req.getParameter("lastname");
        String loginUsername = req.getParameter("username");
        String loginPassword = req.getParameter("password");
        String hashPassword = BCrypt.hashpw(loginPassword, BCrypt.gensalt());



        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");

        String sqlQuery1 = "INSERT INTO credentials (username, password) VALUES (?, ?)";
        String sqlQuery2 = "INSERT INTO customers (first_name, last_name, credential_id) VALUES (?, ?, ?)";

        Connection dbConnection = null;
        PreparedStatement dbStatement1 = null,  dbStatement2 = null;
        ResultSet dbResultSet = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Vinith.1@");
            dbConnection.setAutoCommit(false);

            dbStatement1 = dbConnection.prepareStatement(sqlQuery1,  Statement.RETURN_GENERATED_KEYS);
            dbStatement2 = dbConnection.prepareStatement(sqlQuery2);

            dbStatement1.setString(1,loginUsername);
            dbStatement1.setString(2,hashPassword);

            int noOfRowsAffected =  dbStatement1.executeUpdate() ;

            if(noOfRowsAffected > 0) {
                dbResultSet = dbStatement1.getGeneratedKeys();
                dbResultSet.next();

                int credentail_id = dbResultSet.getInt(1);

                dbStatement2.setString(1, firstName);
                dbStatement2.setString(2, lastName);
                dbStatement2.setInt(3, credentail_id);

                noOfRowsAffected =  dbStatement2.executeUpdate();

                if(noOfRowsAffected > 0) {
                    dbConnection.commit();

                    out.println("<p>");
                    out.println("Congratulations on becoming a member.");
                    out.println("/<p>");

                }
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            try {
                dbConnection.rollback();
            }  catch (SQLException e1) {
                e1.printStackTrace();
            }
            e.printStackTrace();

            out.println("<p>");
            out.println("Arghh! There seems to be an issue while saving your information. Please try again.");
            out.println("</p>");
        } finally {
            try {
                if(dbResultSet != null) {
                    dbResultSet.close();
                }
                if(dbStatement1 != null) {
                    dbStatement1.close();
                }
                if(dbStatement2 != null) {
                    dbStatement2.close();
                }
                if(dbConnection != null) {
                    dbConnection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        out.println("</body>");
        out.println("</html>");
    }
}
