package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class DevopsController {
	@GetMapping(value = "/get") // /get==> is a endPoint
	public String get() {
		return "Hello World";
	}

	@GetMapping(value = "/getName/{a}")
	public String getThis(@PathVariable String a) {
		return "Hello" + " " + a;
	}

	@GetMapping(value = "/getAccess")
	public String getAc(@RequestParam String username, @RequestParam String password) {
		if (username.equals("Nithiyasri") && password.equals("Nithiya@0304")) {
			return "Access allowed";
		} else { // http://localhost:8080/getAccess?username=Nithiya&password=Nithiya@123
			return "Access denied";
		}
	}

}
