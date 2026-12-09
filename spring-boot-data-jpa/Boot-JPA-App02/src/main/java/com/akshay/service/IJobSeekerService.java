package com.akshay.service;

import com.akshay.entity.JobSeeker;

import java.util.Optional;

public interface IJobSeekerService {
    // save operations/ insert operations
    String register(JobSeeker seeker); // save/insert operation save(-)
    String registerAll(Iterable<JobSeeker> jobSeekers);//  to save more than one job seeker - saveAll(-)
    // count operation
    long totalJobSeekerCount(); // count() - give total no of job seeker count
    // check operation / exists operation
    String checkAvailabilityById(int id); // existsById() - checks whether a job seeker avaialble in db

    // load operation

    // load all
    Iterable<JobSeeker> showAllJobSeeker(); // findAll()

    // load all by id - multiple job seeker by id
    Iterable<JobSeeker> showAllJobSeekerById(Iterable<JobSeeker> ids); // findAllById

    // load by id - single
    Optional<JobSeeker> showJobSeekerById(int id);

    String findJobSeekerById(int id);
    JobSeeker fetchJobSeekerById(int id);
    String hikeSalary(int id, double hikePercentage);
    String registerOrUpdateJobSeeker(JobSeeker jobSeeker);

    // delete operation
    String removeJobSeekerById(int id);
    String removeAllJobSeekerById(Iterable<JobSeeker> ids);
    String removeAllJobSeekers();


}

