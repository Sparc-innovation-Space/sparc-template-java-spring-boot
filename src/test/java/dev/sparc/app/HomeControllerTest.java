package dev.sparc.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HomeControllerTest {

	@Test
	void healthzAnswersOk() {
		assertEquals("ok\n", new HomeController().healthz());
	}

	@Test
	void theHomePageIsHtml() {
		assertTrue(new HomeController().home().contains("<h1>Hello from Java and Spring Boot</h1>"));
	}
}
