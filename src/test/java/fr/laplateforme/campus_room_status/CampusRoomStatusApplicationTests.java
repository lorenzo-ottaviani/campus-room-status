package fr.laplateforme.campus_room_status;

import fr.laplateforme.campus_room_status.config.CampusProperties;
import fr.laplateforme.campus_room_status.config.WebConfig;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CampusRoomStatusApplicationTests {

	@Autowired
	private CampusProperties campusProperties;

	@Autowired
	private OpenAPI openAPI;

	@Autowired
	private WebConfig webConfig;

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
		assertAll("Context and configuration verification",
				// CampusProperties verification
				() -> assertThat(campusProperties).isNotNull(),
				() -> assertThat(campusProperties.api().version()).isEqualTo("1.0.0"),
				() -> assertThat(campusProperties.google().credentialsPath()).isNotBlank(),
				() -> assertThat(campusProperties.google().delegatedAdminEmail()).contains("@"),
				() -> assertThat(campusProperties.google().customerId()).isNotBlank(),
				() -> assertThat(campusProperties.cache().buildingsRoomsTtlMinutes()).isEqualTo(60),
				() -> assertThat(campusProperties.cache().eventsTtlMinutes()).isEqualTo(2),
				() -> assertThat(campusProperties.room().upcomingThresholdMinutes()).isEqualTo(30),

				// OpenAPI verification
				() -> assertThat(openAPI).isNotNull(),
				() -> assertThat(openAPI.getInfo().getTitle()).isEqualTo("Campus Room Status API"),
				() -> assertThat(openAPI.getInfo().getVersion()).isEqualTo("1.0.0"),
				() -> assertThat(openAPI.getServers())
						.hasSize(1)
						.first()
						.extracting(Server::getUrl)
						.isEqualTo("/"),

				// WebConfig verification
				() -> assertThat(webConfig).isNotNull(),
				() -> mockMvc.perform(options("/api/v1/rooms")
								.header(HttpHeaders.ORIGIN, "http://localhost:3000")
								.header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "GET"))
						.andExpect(status().isOk())
						.andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "http://localhost:3000"))
						.andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, "GET"))
						.andExpect(header().string(HttpHeaders.ACCESS_CONTROL_MAX_AGE, "3600"))
		);
	}
}
