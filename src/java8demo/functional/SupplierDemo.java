package java8demo.functional;

import java.time.LocalDateTime;
import java.util.function.Supplier;

class SupplierImpl implements Supplier<LocalDateTime> {

	@Override
	public LocalDateTime get() {
		return LocalDateTime.now();
	}
	
}

public class SupplierDemo {
	
	public static void main(String[] args) {
//		SupplierImpl supplier = new SupplierImpl();
//		System.out.println("Supplier-->"+ supplier.get());
		
		Supplier<LocalDateTime> supplier = () -> LocalDateTime.now();
		
		System.out.println("Supplier-->"+ supplier.get());
		
	}
}
