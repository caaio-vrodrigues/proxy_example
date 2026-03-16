package caio.portfolio.design_pattern.proxy_example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import caio.portfolio.design_pattern.proxy_example.model.DataProcessor;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class ProxyExampleController {
	
	private final DataProcessor dataProcessor;

	@PostMapping
	public ResponseEntity<String> testProxy(
		@RequestParam Long id
	) {
		return ResponseEntity.ok(dataProcessor.process(id));
	}
}