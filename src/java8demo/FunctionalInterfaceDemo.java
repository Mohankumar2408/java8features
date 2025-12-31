package java8demo;

@FunctionalInterface
public interface FunctionalInterfaceDemo {
	
	void print(String msg);
	
	default void m1() {
		System.out.println("Default method 1");
	}
	
	static void m2() {
		System.out.println("Static method 2");
	}

}
