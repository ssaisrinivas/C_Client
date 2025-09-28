package com.example.Client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProxyController {

	@Autowired
	private Service2Client client;

	@GetMapping("/proxy")
	public String proxy() {

		return client.fetchData();
	}

}
