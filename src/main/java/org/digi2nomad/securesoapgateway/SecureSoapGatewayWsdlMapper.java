package org.digi2nomad.securesoapgateway;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("wsdl-mapper")
public class SecureSoapGatewayWsdlMapper {
	private Map<String, String> mapper = new HashMap<>();

	public Map<String, String> getMapper() {
		return mapper;
	}
}
