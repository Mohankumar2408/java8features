package java8demo.codingquestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondLargestNumber {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 30, 25, 45, 55, 20);
		
		int secondLargestNumber = numbers.stream()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.get();
		
		System.out.println(secondLargestNumber);
	}
}
