package com.corebackend.OrchestrationLayer.health;

import com.corebackend.domain.health.HealthStatus;
import org.springframework.stereotype.Service;

@Service
public class CheckHealthUseCase {

	public HealthStatus check() {
		return new HealthStatus("UP");
	}
}
