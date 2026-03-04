package analytics;

import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class SalesDashboard {

    static Connection con;

    public static void main(String[] args) {

        try {

            con = DBConnection.getConnection();

            Scanner sc = new Scanner(System.in);

            int choice;

            do {

                System.out.println("\n===== SALES ANALYTICS DASHBOARD =====");
                System.out.println("1. Total Sales Revenue");
                System.out.println("2. Sales by Product");
                System.out.println("3. Sales by Customer");
                System.out.println("4. Monthly Sales Analysis");
                System.out.println("5. Top Product");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        totalSales();
                        break;

                    case 2:
                        salesByProduct();
                        break;

                    case 3:
                        salesByCustomer();
                        break;

                    case 4:
                        monthlySales();
                        break;

                    case 5:
                        topProduct();
                        break;

                }

            } while (choice != 6);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void totalSales() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT SUM(revenue) FROM fact_sales");

        if (rs.next()) {
            System.out.println("\nTotal Revenue: " + rs.getInt(1));
        }
    }

    static void salesByProduct() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT product_name, SUM(revenue) " +
                "FROM fact_sales JOIN dim_product " +
                "ON fact_sales.product_id = dim_product.product_id " +
                "GROUP BY product_name");

        System.out.println("\nSales by Product:");

        while (rs.next()) {

            System.out.println(rs.getString(1) + " : " + rs.getInt(2));
        }
    }

    static void salesByCustomer() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT customer_name, SUM(revenue) " +
                "FROM fact_sales JOIN dim_customer " +
                "ON fact_sales.customer_id = dim_customer.customer_id " +
                "GROUP BY customer_name");

        System.out.println("\nSales by Customer:");

        while (rs.next()) {

            System.out.println(rs.getString(1) + " : " + rs.getInt(2));
        }
    }

    static void monthlySales() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT month, SUM(revenue) " +
                "FROM fact_sales JOIN dim_time " +
                "ON fact_sales.time_id = dim_time.time_id " +
                "GROUP BY month");

        System.out.println("\nMonthly Sales:");

        while (rs.next()) {

            System.out.println("Month " + rs.getInt(1) + " : " + rs.getInt(2));
        }
    }

    static void topProduct() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT product_name, SUM(revenue) AS total " +
                "FROM fact_sales JOIN dim_product " +
                "ON fact_sales.product_id = dim_product.product_id " +
                "GROUP BY product_name " +
                "ORDER BY total DESC LIMIT 1");

        if (rs.next()) {

            System.out.println("\nTop Selling Product: " + rs.getString(1));
        }
    }
}2