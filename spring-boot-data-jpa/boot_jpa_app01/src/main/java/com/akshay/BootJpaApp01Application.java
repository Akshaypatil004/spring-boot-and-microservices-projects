package com.akshay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.akshay.entity.Doctor;
import com.akshay.service.IDoctorService;

@SpringBootApplication
public class BootJpaApp01Application {

	public static void main(String[] args) {
		// get IoC container
		ApplicationContext ctx =  SpringApplication.run(BootJpaApp01Application.class, args);

		// get the service clas obj
		IDoctorService service = ctx.getBean("doctorservice",IDoctorService.class);

		try{
			// create doctor class object
			Doctor doc = new Doctor();
			doc.setDocterName("Raja");
			doc.setSpecialization("MD-Cardio");
			doc.setIncome(890000D);

			// invoke the register method
			String result = service.registerDoctor(doc);
			System.out.println(result);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		// close the IOC container
		((ConfigurableApplicationContext)ctx).close();
	}


}
