package dao;


import db.DBUtil;
import model.Contribution;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContributionDao {
    public  boolean saveContribution(Contribution contribution){
        String sql = "INSERT INTO contributions (id,employer_epf, employer_etf, employee_epf) VALUES (?, ?, ?, ?)";

        try(Connection conn = DBUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1,contribution.getId());
            stmt.setDouble(2,contribution.getEmployerEPF());
            stmt.setDouble(3,contribution.getEmployerETF());
            stmt.setDouble(4,contribution.getEmployeeEPF());

            return stmt.executeUpdate()>0;


        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }


    public List<Contribution> getAllContributions() {
        List<Contribution> list = new ArrayList<>();
        String sql = "SELECT * FROM contributions";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

























































































            
            while (rs.next()) {
                Contribution contribution = new Contribution();
                contribution.setId(rs.getInt("id")); // <-- MUST match exact column name
                contribution.setEmployerEPF(rs.getDouble("employer_epf"));
                contribution.setEmployerETF(rs.getDouble("employer_etf"));
                contribution.setEmployeeEPF(rs.getDouble("employee_epf"));

                list.add(contribution);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean updateContribution(int id, Contribution contribution) {
        String sql = "UPDATE contributions SET employer_epf=?, employer_etf=?, employee_epf=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Bind values
            stmt.setDouble(1, contribution.getEmployerEPF());
            stmt.setDouble(2, contribution.getEmployerETF());
            stmt.setDouble(3, contribution.getEmployeeEPF());
            stmt.setInt(4, id);

            // Execute update
            int rows = stmt.executeUpdate();
            System.out.println("Rows updated: " + rows); // debug print
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteContribution(int id) {
        String sql = "DELETE FROM contributions WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            System.out.println("Rows deleted: " + rows); // debug
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
