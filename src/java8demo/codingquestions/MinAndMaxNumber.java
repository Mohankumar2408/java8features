package java8demo.codingquestions;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MinAndMaxNumber {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 20, 43, 90, 5, 92, 15);

		int max = numbers.stream().max(Comparator.naturalOrder()).get();
		System.out.println(max);

		int min = numbers.stream().min(Comparator.naturalOrder()).get();
		System.out.println(min);

		int maxNumber = Collections.max(numbers);
		int minNumber = Collections.min(numbers);

		System.out.println(maxNumber);
		System.out.println(minNumber);
	}
}
