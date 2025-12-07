package aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect//Marks this class as and Aspect Specific class
public class AudianceWithAround {
	
	//Defining a PointCut method
	@Pointcut("execution(* aop.*.perform(..))")
	private void myPointCut() {}
	
	public void takeSeats() {
		System.out.println("Please Take Seats[Around]");
	}
	
	public void turnOfMobile() {
		System.out.println("Please Turn of Mobiles[Around]");
	}
	
	public void clap() {
		System.out.println("clap clap clap[Around]");
	}
	
	public void demandForRefund() {
		System.out.println("Please Give me money back[Around]");
	}
	
	public void leave() {
		System.out.println("Bye. leaving now![Around]");
	}
	@Around("myPointCut()")
	public void monitorPerformance(ProceedingJoinPoint joinPoint) {
		try {
			takeSeats();
			turnOfMobile();
			
			joinPoint.proceed();
			
			clap();
		}
		catch(Throwable e) {
			demandForRefund();
			
		}
		finally {
			leave();
		}
		
	}
}


