package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicate {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 4, 6, 2, 1, 4, 6, 5);

		List<Integer> distinctNumbers = numbers.stream().distinct().sorted().collect(Collectors.toList());

		System.out.println(distinctNumbers);
	}
}
