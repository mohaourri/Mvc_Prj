package com.ehei.gi4.mvcproject;

import com.ehei.gi4.mvcproject.Entities.Patient;
import com.ehei.gi4.mvcproject.Repository.PatientRepository;
import com.ehei.gi4.mvcproject.sec.service.SecurityService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.util.Date;

@SpringBootApplication
public class MvcProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(MvcProjectApplication.class, args);
	}



//@Bean
	CommandLineRunner commandLineRunner(PatientRepository repository) {
		return args -> {
			repository.save( new Patient("Mohammed",new Date(),false,12));
			repository.save( new Patient("Omar",new Date(),false,17));
			repository.save( new Patient("Taybi",new Date(),false,10));
			repository.save( new Patient("ahmed ",new Date(),false,80));


			repository.findAll().forEach(System.out::println);


		};
	}

	//@Bean
	CommandLineRunner saveUsers(SecurityService securityService) {
		return args -> {
			// Créer utilisateurs si n’existent pas
			try {
				securityService.saveNewUser("Mohammed", "123", "123");
				securityService.saveNewUser("yasmine", "123", "123");
				securityService.saveNewUser("Ali", "123", "123");
			} catch (Exception e) {
				System.out.println("Users already exist, skipping creation...");
			}

			// Créer rôles si n’existent pas
			try {
				securityService.saveNewRole("ADMIN", "Administrateur du système");
				securityService.saveNewRole("USER", "Utilisateur standard");
			} catch (Exception e) {
				System.out.println("Roles already exist, skipping creation...");
			}

			// Ajouter rôles aux utilisateurs
			securityService.addRoleToUser("Mohammed", "ADMIN");
			securityService.addRoleToUser("Mohammed", "USER");
			securityService.addRoleToUser("yasmine", "USER");
			securityService.addRoleToUser("Ali", "USER");
		};
	}

}
