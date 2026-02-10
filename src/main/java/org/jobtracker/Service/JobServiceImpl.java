package org.jobtracker.Service;

import org.jobtracker.model.JobApplication;
import org.jobtracker.model.JobApplicationStauts;
import org.jobtracker.model.User;
import org.jobtracker.storage.DBConnection;
import org.jobtracker.storage.JobApplicationDAO;
import org.jobtracker.storage.JobApplicationDAOImpl;

import java.sql.Connection;
import java.util.List;

public class JobServiceImpl implements JobService {

    private JobApplicationDAO jobApplicationDAO;

    public JobServiceImpl() {
        jobApplicationDAO = new JobApplicationDAOImpl();
    }

    @Override
    public boolean addJob(JobApplication jobApplication) {
        return jobApplicationDAO.addJobApplication(jobApplication);
    }

    @Override
    public List<JobApplication> viewJob(int userId) {
        return jobApplicationDAO.getJobApplication(userId);
    }

    @Override
    public boolean updateStatus(int jobId, JobApplicationStauts stauts) {
        return jobApplicationDAO.updateJobApplication(jobId, stauts);
    }

    @Override
    public boolean deleteApplication(int jobId, int userId) {
        return jobApplicationDAO.deleteApplication(jobId, userId);
    }
}
