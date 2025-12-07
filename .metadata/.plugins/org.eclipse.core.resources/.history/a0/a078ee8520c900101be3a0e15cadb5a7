package aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect//Marks this class as and Aspect Specific class
public class Audiance {
	
	//Defining a PointCut method
	@Pointcut("execution(* aop.*.perform(..))")
	private void myPointCut() {}
	@Before("myPointCut()")
	public void takeSeats() {
		System.out.println("Please Take Seats");
	}
	@Before("myPointCut()")
	public void turnOfMobile() {
		System.out.println("Please Turn of Mobiles");
	}
	@AfterReturning("myPointCut()")
	public void clap() {
		System.out.println("clap clap clap");
	}
	@AfterThrowing("myPointCut()")
	public void demandForRefund() {
		System.out.println("Please Give me money back");
	}
	@After("myPointCut()")
	public void leave() {
		System.out.println("Bye. leaving now!");
	}
	
}


