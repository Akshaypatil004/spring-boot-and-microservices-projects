package com.akshay.runner;

import com.akshay.entity.JobSeeker;
import com.akshay.service.IJobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobSeekerRunner implements CommandLineRunner {

    @Autowired
    private IJobSeekerService service;
    @Override
    public void run(String... args) throws Exception {
        // register job seeker operation
        try {
           // create entity object
//            JobSeeker seeker = new JobSeeker("Rajesh","Vizag","B.E",890000D,"rajesh@gmail.com");
//
//            // invoke the businees method
//            String resultMsg = service.register(seeker);
//            System.out.println(resultMsg);

            // save all /registerAll
            JobSeeker js1=new JobSeeker("ramesh", "hyd6","B.E", 50090D, "ramesh@g.com");
            JobSeeker js2=new JobSeeker("suresh", "vizag4","B.Tech", 70200D, "nagesh@g.com");
            JobSeeker js3=new JobSeeker("mahesh", "vizag2","B.E", 70000D, "mahesh@g.com");
            JobSeeker js4=new JobSeeker("1Ramesh", "hyd1","B.E", 50400D, "ramesh@g.com");
            JobSeeker js5=new JobSeeker("2Suresh", "vizag1","B.Tech", 71010D, "nagesh@g.com");
            JobSeeker js6=new JobSeeker("3Mahesh", "vizag3","B.E", 70100D, "mahesh@g.com");

            List<JobSeeker> list=List.of(js1,js2,js3,js4,js5,js6);

            String resultMsg = service.registerAll(list);
            System.out.println(resultMsg);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
