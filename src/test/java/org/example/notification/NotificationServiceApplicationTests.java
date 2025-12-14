package org.example.notification;

import org.example.notification.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class NotificationServiceApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@TestConfiguration
	static class TestConfig {
		@Bean
		public EmailService emailService() {
			return new EmailService() {
				@Override
				public void sendCustomEmail(String toEmail, String subject, String message) {
					System.out.println("[TEST] Мок отправки email на: " + toEmail);
				}

				@Override
				public void sendUserCreatedEmail(String toEmail) {
					System.out.println("[TEST] Мок отправки email о создании на: " + toEmail);
				}

				@Override
				public void sendUserDeletedEmail(String toEmail) {
					System.out.println("[TEST] Мок отправки email об удалении на: " + toEmail);
				}
			};
		}
	}

	@Test
	void testSendEmailViaRestApi() throws Exception {
		String requestJson = """
        {
            "toEmail": "integration-test@example.com",
            "subject": "Интеграционный тест",
            "message": "Проверка REST API отправки email"
        }
        """;

		mockMvc.perform(post("/api/notifications/email")
						.contentType(MediaType.APPLICATION_JSON)
						.content(requestJson))
				.andExpect(status().isOk())
				.andExpect(content().string("Email отправлен успешно")); // ← Без email
	}

	@Test
	void testNotifyUserCreated() throws Exception {
		mockMvc.perform(post("/api/notifications/user-created")
						.param("email", "user-created-test@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().string("Уведомление о создании отправлено")); // ← Без email
	}

	@Test
	void testNotifyUserDeleted() throws Exception {
		mockMvc.perform(post("/api/notifications/user-deleted")
						.param("email", "user-deleted-test@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().string("Уведомление об удалении отправлено")); // ← Без email
	}
}
