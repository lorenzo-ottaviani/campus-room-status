package fr.laplateforme.campus_room_status;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CampusRoomStatusApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampusRoomStatusApplication.class, args);
	}

}
