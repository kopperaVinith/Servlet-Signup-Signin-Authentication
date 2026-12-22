package com.codegnan.app.javawebapp06.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class SigninPageServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");

        String sqlQuery = """
                SELECT first_name, last_name, password
                FROM customers
                INNER JOIN credentials USING(credential_id)
                WHERE username = ? 
                """;
        Connection dbConnection = null;
        PreparedStatement dbStatement = null;
        ResultSet dbResultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060", "root", "Vinith.1@");
            dbStatement = dbConnection.prepareStatement(sqlQuery);

            dbStatement.setString(1, username);

            dbResultSet = dbStatement.executeQuery();
            if (dbResultSet.next()) {

                String hasedPssword = dbResultSet.getString(3);
                if(BCrypt.checkpw(password,hasedPssword)) {
                    String firstName = dbResultSet.getString(1);
                    String lastName = dbResultSet.getString(2);

                    out.println("<p>");
                    out.println("Welcome " + firstName + " " + lastName);
                    out.println("</p>");

                } else {
                    out.println("<p>");
                    out.println("Invalid Password");
                    out.println("<br>");
                    out.println("<a href =\"signin-form.html\"> Try Again </a>");
                    out.println("</p>");
                }
            } else {
                out.println("<p>");
                out.println("Invalid username or password.");
                out.println("<br>");
                out.println("<a href=\"signin-form.html\">Try Again </a>");
                out.println("</p>");
            }
        } catch (ClassNotFoundException exception) {
            exception.printStackTrace();
        } catch (SQLException exception) {
            exception.printStackTrace();
        } finally {
            try {
                if (dbStatement != null) {
                    dbStatement.close();
                }

                if (dbConnection != null) {
                    dbConnection.close();
                }
            } catch (SQLException exception) {
                exception.printStackTrace();
            }
        }

        out.println("</body>");
        out.println("</html>");


    }
}
