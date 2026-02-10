package org.jobtracker.main;

import org.jobtracker.Service.AuthService;
import org.jobtracker.Service.AuthServiceImpl;
import org.jobtracker.Service.JobService;
import org.jobtracker.Service.JobServiceImpl;
import org.jobtracker.model.JobApplication;
import org.jobtracker.model.JobApplicationStauts;
import org.jobtracker.model.User;

import java.util.List;
import java.util.Scanner;

public class JobTrackerApp {

    private static AuthService authService = new AuthServiceImpl();
    private static JobService jobService = new JobServiceImpl();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println(" JOB APPLICATION TRACKER ");

        User currentUser = authenticate();

        if(currentUser != null) {
            showMenu(currentUser);
        }
    }

    private static User authenticate() {

        System.out.println("1. If new user, Create Account");
        System.out.println("2. Existing User, Login");

        System.out.println();
        System.out.print("Enter choice : ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Username : ");
        String username = scanner.nextLine();

        System.out.print("Enter Password : ");
        String password = scanner.nextLine();

        if(choice == 1) {

            boolean success = authService.register(username, password);
            if(!success) {
                System.out.println("Registration Failed!!!");
                return null;
            }

            System.out.println("Registration Successful. Please login!!!");
        }

        User user = authService.login(username, password);
        if(user == null) {
            System.out.println("Invalid Credential...");
        }

        return user;
    }

    private static void showMenu(User user) {

        while(true) {

            System.out.println("=============================");
            System.out.println("             Menu            ");
            System.out.println("=============================");
            System.out.println("1. Add Job Application");
            System.out.println("2. View My Application");
            System.out.println("3. Update Application Status");
            System.out.println("4. Delete Application");
            System.out.println("5. Exit");
            System.out.println("=============================");

            System.out.print("Choose option : ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1 :
                    addJob(user);
                    break;

                case 2 :
                    viewApplications(user);
                    break;

                case 3 :
                    updateStatus();
                    break;

                case 4 :
                    deleteApplication(user);
                    break;

                case 5 :
                    System.out.println("Chiao....");
                    return;

                default:
                    System.out.println("Invalid Option!!!");
            }
        }
    }

    private static void addJob(User user) {

        System.out.print("Enter CompanyName : ");
        String companyName = scanner.nextLine();

        System.out.print("Enter Role : ");
        String role = scanner.nextLine();

        System.out.println("Anything you want to keep in mind (notes) : ");
        String note = scanner.nextLine();

        JobApplication jobApplication = new JobApplication(0, user.getId(), companyName, role, JobApplicationStauts.APPLIED, note);

        boolean success = jobService.addJob(jobApplication);

        if(success) {
            System.out.println("Job Application added successfully!!!");
        } else {
            System.out.println("Failed to add Job Application...");
        }
    }

    private static void viewApplications(User user) {

        List<JobApplication> jobApplicationList = jobService.viewJob(user.getId());

        if(jobApplicationList.isEmpty()) {
            System.out.println("No Job Application Found...");
        }

        System.out.println();
        int i = 1;

        System.out.println("Job Applications");
        for(JobApplication jobApplication : jobApplicationList) {
            System.out.println("=============================");
            System.out.println("S. No. : " + i++);
            System.out.println("Id : " + jobApplication.getId());
            System.out.println("Company : " + jobApplication.getComanyName());
            System.out.println("Role : " + jobApplication.getRole());
            System.out.println("Status : " + jobApplication.getApplicationStauts());
            System.out.println("Note : " + jobApplication.getNotes());
        }
        System.out.println();
    }

    private static void updateStatus() {

        System.out.print("Enter Application ID : ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Choose Status : ");
        for(JobApplicationStauts status : JobApplicationStauts.values()) {
            System.out.println(status);
        }

        String newStatus = scanner.next().toUpperCase();

        try {

            JobApplicationStauts jobApplicationStauts = JobApplicationStauts.valueOf(newStatus);
            boolean success = jobService.updateStatus(id, jobApplicationStauts);

            if(success) {
                System.out.println("Status Updated Successfully!!!");
            } else {
                System.out.println("Failed to Update Status...");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Status Entered...");
        }
    }

    private static void deleteApplication(User user) {

        System.out.print("Enter Application ID : ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean success = jobService.deleteApplication(id, user.getId());

        if(success) {
            System.out.println("Application Deleted Successfully!!!");
        } else {
            System.out.println("Application not founded...");
        }
    }
}
