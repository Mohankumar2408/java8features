package java8demo.functional;

class ThreadDemo implements Runnable {

	@Override
	public void run() {
		System.out.println("Printing inside run method");

	}

}

public class RunnableLambdaExample {
	public static void main(String[] args) {
		Thread thread = new Thread(new ThreadDemo());
		thread.start();

		Thread threadLambda = new Thread(() -> System.out.println("run method from lambda..."));
		threadLambda.start();
	}
}
