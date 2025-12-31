package java8demo.functional;

import java.util.function.Consumer;

class ConsumerImpl implements Consumer<String> {

	@Override
	public void accept(String t) {
		System.out.println("Input--->" + t);
	}

}

public class ConsumerDemo {
	public static void main(String[] args) {
//		ConsumerImpl consumer = new ConsumerImpl();
//		consumer.accept("Hello Mohan");
		
		Consumer<String> consumer = s -> System.out.println("Input==>"+ s);
		consumer.accept("Sathish");
	}
}
