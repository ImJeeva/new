package Polymorphism;

public class PassengerPlane extends Plane {
  
	@Override 
	public void takeOff() {    
		
		System.out.println("PassengerPlane is TakeOff");
		
	}
	
	public void carry(){  
		System.out.println("Carry Passengers ");
		
	}

}
