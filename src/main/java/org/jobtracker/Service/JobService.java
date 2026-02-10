package org.jobtracker.Service;

import org.jobtracker.model.JobApplication;
import org.jobtracker.model.JobApplicationStauts;
import org.jobtracker.model.User;

import java.util.List;

public interface JobService {

    boolean addJob(JobApplication jobApplication);

    List<JobApplication> viewJob(int userId);

    boolean updateStatus(int jobId, JobApplicationStauts stauts);

    boolean deleteApplication(int jobId, int userId);
}
