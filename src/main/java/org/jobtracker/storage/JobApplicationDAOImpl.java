package org.jobtracker.storage;

import org.jobtracker.model.JobApplication;
import org.jobtracker.model.JobApplicationStauts;
import org.jobtracker.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JobApplicationDAOImpl implements JobApplicationDAO {

    private Connection connection;

    public JobApplicationDAOImpl() {
        connection = DBConnection.getInstance().getConnection();
    }

    @Override
    public List<JobApplication> getJobApplication(int userId) {

        List<JobApplication> jobApplications = new ArrayList<>();

        String sql = "SELECT * FROM job_applications WHERE user_id = ? ORDER BY id";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()) {
                jobApplications.add(new JobApplication(
                        resultSet.getInt("id"),
                        resultSet.getInt("user_id"),
                        resultSet.getString("company_name"),
                        resultSet.getString("role"),
                        JobApplicationStauts.valueOf(resultSet.getString("status")),
                        resultSet.getString("notes")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error on fetching records " + e.getMessage());
        }

        return jobApplications;
    }

    @Override
    public boolean addJobApplication(JobApplication jobApplication) {

        String sql = "INSERT INTO job_applications (user_id, company_name, role, status, notes) VALUES (?, ?, ?, ?, ?)";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, jobApplication.getUserId());
            preparedStatement.setString(2, jobApplication.getComanyName());
            preparedStatement.setString(3, jobApplication.getRole());
            preparedStatement.setString(4, jobApplication.getApplicationStauts().name());
            preparedStatement.setString(5, jobApplication.getNotes());

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean updateJobApplication(int jobID, JobApplicationStauts status) {

        String sql = "UPDATE job_applications SET status = ? WHERE id = ?";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, status.name());
            preparedStatement.setInt(2, jobID);

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean deleteApplication(int jobId, int userId) {

        String sql = "DELETE FROM job_applications WHERE id = ? AND user_id = ?";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, jobId);
            preparedStatement.setInt(2, userId);

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
