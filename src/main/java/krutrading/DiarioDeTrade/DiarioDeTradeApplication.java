package krutrading.DiarioDeTrade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication

@RestController
@RequestMapping
public class DiarioDeTradeApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiarioDeTradeApplication.class, args);
	}

	@GetMapping("/boasvindas")
	public String boasVindas(){
		return "Essa é minha primeira mensagem nessa rota de trade";
	}
}
