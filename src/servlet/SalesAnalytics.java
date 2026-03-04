package servlet;

import database.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class SalesAnalytics extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT SUM(revenue) FROM fact_sales");

            int total = 0;

            if (rs.next()) {
                total = rs.getInt(1);
            }

            out.println("<h1>Total Sales: " + total + "</h1>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
