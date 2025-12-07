package aop;

import org.springframework.stereotype.Component;

@Component
public class Singer {
	
	public void perform() {
		System.out.println("Singing a Songg...");
	}
}


