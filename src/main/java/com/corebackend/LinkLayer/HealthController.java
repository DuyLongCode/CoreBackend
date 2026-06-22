package com.corebackend.LinkLayer;

import com.corebackend.OrchestrationLayer.health.CheckHealthUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

	private final CheckHealthUseCase checkHealthUseCase;

	public HealthController(CheckHealthUseCase checkHealthUseCase) {
		this.checkHealthUseCase = checkHealthUseCase;
	}

	@GetMapping("/health")
	public Map<String, String> health() {
		var status = checkHealthUseCase.check();
		return Map.of("status", status.value());
	}
}
