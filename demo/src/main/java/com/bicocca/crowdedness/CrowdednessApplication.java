package com.bicocca.crowdedness;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.bicocca.crowdedness.model.CrowdednessData;
import com.bicocca.crowdedness.repository.CrowdednessRepository;

@SpringBootApplication
public class CrowdednessApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrowdednessApplication.class, args);
	}

	@Bean
	ApplicationRunner runner(CrowdednessRepository repository) {
		return args -> {
			
			repository.deleteAll();
			
			// save a couple of crowdedness data
			repository.save(new CrowdednessData("2024-03-01", "10:00", "U14 - Ala nord", "70"));
			repository.save(new CrowdednessData("2024-03-01", "14:30", "U14 - Ala sud", "50"));
			repository.save(new CrowdednessData("2024-03-02", "18:00", "U14 - Ala est", "30"));
			
			// fetch all crowdedness data
			System.out.println("Crowdedness Data found with findAll():");
			System.out.println("-------------------------------");
			for (CrowdednessData data : repository.findAll()) {
				System.out.println(data);
			}
			System.out.println();
		};
	}

}
