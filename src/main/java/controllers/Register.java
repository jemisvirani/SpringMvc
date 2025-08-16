package controllers;


import dbcon.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/registerForm")
public class Register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");

        String myName = req.getParameter("name");
        String myEmail = req.getParameter("email");
        String myPassword = req.getParameter("password");
        String myCity = req.getParameter("city");

        try {
            Connection connection = DbConnection.getConnection();

            String insert_sql_query = "INSERT INTO register VALUES(?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(insert_sql_query);
            preparedStatement.setString(1, myName);
            preparedStatement.setString(2, myEmail);
            preparedStatement.setString(3, myPassword);
            preparedStatement.setString(4, myCity);

            int count = preparedStatement.executeUpdate();
            if (count > 0){
                out.println("<h3 style='color:green'> Register successfully </h3>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("/login.html");
                requestDispatcher.include(req,resp);
            }else {
                out.println("<h3 style='color:red' User not registered duo to some error</h3>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("/register.html");
                requestDispatcher.include(req,resp);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
