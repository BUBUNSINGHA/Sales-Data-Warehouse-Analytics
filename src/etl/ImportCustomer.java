package etl;

import database.DBConnection;
import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ImportCustomer {

    public static void main(String[] args) {

        String file = "csv/customers.csv";

        try {

            Connection con = DBConnection.getConnection();

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String sql = "INSERT INTO dim_customer VALUES (?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(data[0]));
                ps.setString(2, data[1]);
                ps.setString(3, data[2]);

                ps.executeUpdate();
            }

            System.out.println("Customer Data Imported Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}