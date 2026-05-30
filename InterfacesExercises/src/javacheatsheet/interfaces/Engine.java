package javacheatsheet.interfaces;

public interface Engine extends TurboEngine {
	void checkEngine();
}

class MyEngine implements Engine {
	
	 @Override
	 public void checkEngine() {
		 System.out.println("The engine is being checked");
	 }
	 
	 @Override
	 public void boost() {
		 System.out.println("The engine has a turbo installed");
	 }
}
