package springSec.artifcant1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
public class AccountController {
	
	@GetMapping("/account")
	public String getAccount() {
		return "Account details with Basic security";
	}
}