package dev.sparc.app;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** /healthz for the platform, / for a page. */
@RestController
public class HomeController {

	static final String PAGE = """
			<!doctype html>
			<html lang="en"><head><meta charset="utf-8"><title>Java + Spring Boot on SPARC Cloud</title></head>
			<body><h1>Hello from Java and Spring Boot</h1><p>Edit src/main/java, commit, and push to deploy.</p></body></html>
			""";

	@GetMapping(value = "/healthz", produces = MediaType.TEXT_PLAIN_VALUE)
	public String healthz() {
		return "ok\n";
	}

	@GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
	public String home() {
		return PAGE;
	}
}
