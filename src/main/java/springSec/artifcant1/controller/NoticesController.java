package springSec.artifcant1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class NoticesController {
	
	@GetMapping("/notices")
	public String getBalance() {
		return "Notices with Basic security";
	}
}