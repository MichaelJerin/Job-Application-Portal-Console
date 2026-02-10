package org.jobtracker.storage;

import org.jobtracker.model.JobApplication;
import org.jobtracker.model.JobApplicationStauts;
import org.jobtracker.model.User;

import java.util.List;

public interface JobApplicationDAO {

    boolean addJobApplication(JobApplication jobApplication);

    List<JobApplication> getJobApplication(int userId);

    boolean updateJobApplication(int jobId, JobApplicationStauts status);

    boolean deleteApplication(int jobId, int userId);
}
