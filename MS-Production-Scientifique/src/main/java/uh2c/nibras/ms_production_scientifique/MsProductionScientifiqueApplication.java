package uh2c.nibras.ms_production_scientifique;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;



@EnableDiscoveryClient
@SpringBootApplication
public class MsProductionScientifiqueApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsProductionScientifiqueApplication.class, args);
	}

}
