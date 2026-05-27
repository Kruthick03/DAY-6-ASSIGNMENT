package com.day6minibugtracker.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.day6minibugtracker.models.Bug;
import com.day6minibugtracker.util.DBUtil;

public class BugDAO {

    public void insertBug(Bug bug) {

        String query =
                "INSERT INTO bugs(id, title, severity, assigned_to, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, bug.getId());
            preparedStatement.setString(2, bug.getTitle());
            preparedStatement.setString(3, bug.getSeverity());
            preparedStatement.setString(4, bug.getAssignedTo());
            preparedStatement.setString(5, "Open");

            preparedStatement.executeUpdate();

            System.out.println("Bug inserted into database successfully!");

        } catch (SQLException e) {
            System.err.println("Database Error while inserting bug: " + e.getMessage());
            throw new RuntimeException("Failed to insert bug", e);
        }
    }

    public void getAllBugs() {

        String query = "SELECT * FROM bugs";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            boolean hasResults = false;

            System.out.println("\n===== Database Bugs =====");

            while (resultSet.next()) {
                hasResults = true;

                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Title: " + resultSet.getString("title"));
                System.out.println("Severity: " + resultSet.getString("severity"));
                System.out.println("Assigned To: " + resultSet.getString("assigned_to"));
                System.out.println("Status: " + resultSet.getString("status"));
                System.out.println("--------------------------");
            }

            if (!hasResults) {
                System.out.println("No bugs found in database.");
            }

        } catch (SQLException e) {
            System.err.println("Database Error while retrieving bugs: " + e.getMessage());
            throw new RuntimeException("Failed to retrieve bugs", e);
        }
    }

    public void updateStatus(int id, String newStatus) {

        String query = "UPDATE bugs SET status = ? WHERE id = ?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setString(1, newStatus);
            preparedStatement.setInt(2, id);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug status updated successfully!");
            } else {
                System.out.println("Bug with ID " + id + " not found.");
            }

        } catch (SQLException e) {
            System.err.println("Database Error while updating status: " + e.getMessage());
            throw new RuntimeException("Failed to update bug status", e);
        }
    }

    public void deleteBug(int id) {

        String query = "DELETE FROM bugs WHERE id = ?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted successfully!");
            } else {
                System.out.println("Bug with ID " + id + " not found.");
            }

        } catch (SQLException e) {
            System.err.println("Database Error while deleting bug: " + e.getMessage());
            throw new RuntimeException("Failed to delete bug", e);
        }
    }
}