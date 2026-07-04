package springSec.artifcant1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CardsController {
	
	@GetMapping("/cards")
	public String getCards() {
		return "User cards with Basic security";
	}
}