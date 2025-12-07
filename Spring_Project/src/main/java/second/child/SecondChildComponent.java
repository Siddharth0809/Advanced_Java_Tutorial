package second.child;

import org.springframework.stereotype.Component;

@Component
public class SecondChildComponent {
	public void doManage() {
		System.out.println("Managing second child component");
	}
}