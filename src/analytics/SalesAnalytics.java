package analytics;

import database.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class SalesAnalytics {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            System.out.println("------ SALES ANALYTICS DASHBOARD ------");

            // Total Sales
            ResultSet rs1 = st.executeQuery("SELECT SUM(revenue) FROM fact_sales");

            if (rs1.next()) {
                System.out.println("Total Sales Revenue: " + rs1.getInt(1));
            }

            // Sales by Product
            ResultSet rs2 = st.executeQuery(
                    "SELECT product_name, SUM(revenue) " +
                    "FROM fact_sales JOIN dim_product " +
                    "ON fact_sales.product_id = dim_product.product_id " +
                    "GROUP BY product_name");

            System.out.println("\nSales by Product:");

            while (rs2.next()) {

                System.out.println(rs2.getString(1) + " : " + rs2.getInt(2));
            }

            // Sales by Customer
            ResultSet rs3 = st.executeQuery(
                    "SELECT customer_name, SUM(revenue) " +
                    "FROM fact_sales JOIN dim_customer " +
                    "ON fact_sales.customer_id = dim_customer.customer_id " +
                    "GROUP BY customer_name");

            System.out.println("\nSales by Customer:");

            while (rs3.next()) {

                System.out.println(rs3.getString(1) + " : " + rs3.getInt(2));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}