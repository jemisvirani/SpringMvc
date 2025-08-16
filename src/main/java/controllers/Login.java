package controllers;

import dbcon.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/loginForm")
public class Login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String myEmail = req.getParameter("email");
        String myPassword = req.getParameter("password");

        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");

        try {
            Connection connection = DbConnection.getConnection();

            String select_sql_query = "SELECT * FROM register WHERE email=? AND password=?";

            PreparedStatement preparedStatement = connection.prepareStatement(select_sql_query);

            preparedStatement.setString(1,myEmail);
            preparedStatement.setString(2,myPassword);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                User user = new User();
                user.setName(resultSet.getString("name"));
                user.setEmail(resultSet.getString("email"));
                user.setCity(resultSet.getString("city"));

                HttpSession httpSession = req.getSession();
                httpSession.setAttribute("session_user",user);

                RequestDispatcher requestDispatcher = req.getRequestDispatcher("/profile.jsp");
                requestDispatcher.forward(req,resp);
            }else {
                out.println("<h3 style='color:red'>Email id and password didn't matched </h3>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("/login.html");
                requestDispatcher.include(req,resp);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
