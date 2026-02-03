package interfaces;

interface Camera {
	public void clickPics();
}

interface PhoneCalls {
	public void calling();
}

class CandyCrushGame {
	public void increasePoints() {
		System.out.println("Points increasing on three  match...");
	}

	public void bgMusic() {
		System.out.println("Bg music is playing...");
	}

	public void graphics() {
		System.out.println("Graphics of the game is changing acc to stages of game...");
	}
}

//	We should always extends first and implemnts later.

class Mobile extends CandyCrushGame implements PhoneCalls, Camera {
	@Override
	public void calling() {
		System.out.println("Calling contact through lanline");
	}
	@Override
	public void clickPics() {
		System.out.println("Clicking pics by mobile...");
	}
	
}

public class InterfaceDemo3 {
	public static void main(String[] args) {
		Mobile mobile = new Mobile();
		// Below method are comes from the interface that provides body in the class mobile where body is provided 
		// to the unimplemented methods.
		mobile.calling();
		mobile.clickPics();

		// This below methods are comes from the class that is extended by the main class mobile.
		mobile.bgMusic();
		mobile.increasePoints();
		mobile.graphics();
	}
}
