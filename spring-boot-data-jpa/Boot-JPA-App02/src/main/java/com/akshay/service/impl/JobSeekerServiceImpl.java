package com.akshay.service.impl;

import com.akshay.entity.JobSeeker;
import com.akshay.repository.IJonSeekerRepository;
import com.akshay.service.IJobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class JobSeekerServiceImpl implements IJobSeekerService {

    @Autowired
    private IJonSeekerRepository jobRepo;

    @Override
    public String register(JobSeeker seeker) {
        System.out.println("inside register method");
        System.out.println("-".repeat(30));
        System.out.println("Proxy obj details \nclass name:: " + jobRepo.getClass());
        System.out.println("interfaces  which implements :: " + Arrays.toString(jobRepo.getClass().getInterfaces()) );
        System.out.println("methods :: " + Arrays.toString(jobRepo.getClass().getDeclaredMethods()));
        System.out.println("-".repeat(30));

        // save operation
        JobSeeker saveJobSeekerobj = jobRepo.save(seeker); // save the given entity and return save entity , entity should not be null otherwise exception
        // get id of save job seeker
        int id = saveJobSeekerobj.getId();
        return "Job Seeker object is save with id value : " +id;
    }

    @Override
    public String registerAll(Iterable<JobSeeker> jobSeekers) {
        System.out.println("JobSeekerServiceImpl.registerAll method");

        // save all

        Iterable<JobSeeker> saveAllJobSeeker = jobRepo.saveAll(jobSeekers);
        // prepare a list with ids
        List<Integer> ids = new ArrayList<>();
        ids = StreamSupport.stream(saveAllJobSeeker.spliterator(),false).map(JobSeeker::getId).toList();

        // return message
        return ids.size() + " no.of  JobSeekers are saved with id values :: " + ids;
    }

    @Override
    public long totalJobSeekerCount() {
        return 0;
    }

    @Override
    public String checkAvailabilityById(int id) {
        return "";
    }

    @Override
    public Iterable<JobSeeker> showAllJobSeeker() {
        return null;
    }

    @Override
    public Iterable<JobSeeker> showAllJobSeekerById(Iterable<JobSeeker> ids) {
        return null;
    }

    @Override
    public Optional<JobSeeker> showJobSeekerById(int id) {
        return Optional.empty();
    }

    @Override
    public String findJobSeekerById(int id) {
        return "";
    }

    @Override
    public JobSeeker fetchJobSeekerById(int id) {
        return null;
    }

    @Override
    public String hikeSalary(int id, double hikePercentage) {
        return "";
    }

    @Override
    public String registerOrUpdateJobSeeker(JobSeeker jobSeeker) {
        return "";
    }

    @Override
    public String removeJobSeekerById(int id) {
        return "";
    }

    @Override
    public String removeAllJobSeekerById(Iterable<JobSeeker> ids) {
        return "";
    }

    @Override
    public String removeAllJobSeekers() {
        return "";
    }
}
