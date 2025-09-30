package org.digi2nomad.securesoapgateway.web.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.digi2nomad.securesoapgateway.SecureSoapGatewayUrlMapper;
import org.digi2nomad.securesoapgateway.SecureSoapGatewayWsdlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping(value = "/")
public class SecureSoapGatewayController {
	
	private static Logger log = LoggerFactory.getLogger(SecureSoapGatewayController.class);
	
	
	@Autowired
	SecureSoapGatewayUrlMapper urlMapper;
	
	@Autowired
	SecureSoapGatewayWsdlMapper wsdlMapper;
	
	public SecureSoapGatewayController () {
		super();
		System.out.println(urlMapper.getMapper());
		System.out.println(wsdlMapper.getMapper());
	}
	
	@GetMapping("/*")
	public ResponseEntity<String> getWSDL(HttpServletRequest req) {
		String key = req.getContextPath() + req.getPathInfo();
		log.info("GET REQUEST - WSDL " + key);
		if (req.getParameterMap().containsKey("wsdl")|| req.getParameterMap().containsKey("xsd")) {
			String fetchWsdl = wsdlMapper.getMapper().get(key);
			if (fetchWsdl != null) {
				String wsdl;
				try {
					wsdl = fetchWsdl(fetchWsdl);
				} catch (IOException e) {
					return new ResponseEntity<>(HttpStatus.NOT_FOUND);
				}				
				return ResponseEntity.ok().body(wsdl);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} else {
			String fetchWsdl = wsdlMapper.getMapper().get(key);
			if (fetchWsdl != null) {
				return ResponseEntity.ok().body(fetchWsdl);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public void authenticateAndCallService(@RequestBody String soap) {
		log.info("POST REQUEST - Call Service");
	}
	
	/**
	 * @param urlToFetch
	 * @return
	 * @throws IOException
	 */
	private String fetchWsdl(String urlToFetch) throws IOException {
		StringBuilder result = new StringBuilder();
		URL url = new URL(urlToFetch);
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		conn.setRequestMethod("GET");
		BufferedReader rd = new BufferedReader(new InputStreamReader(
				conn.getInputStream()));
		String line;
		while ((line = rd.readLine()) != null) {
			result.append(line);
		}
		rd.close();
		return result.toString();
	}

}
