package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindMissingNumber {
	public static void main(String[] args) {
		int[] numbers = { 1, 3, 5, 6, 7, 9 };

		int min = Arrays.stream(numbers).min().getAsInt();

		int max = Arrays.stream(numbers).max().getAsInt();

		Set<Integer> existing = Arrays.stream(numbers).boxed().collect(Collectors.toSet());

		List<Integer> missing = IntStream.rangeClosed(min, max).filter(n -> !existing.contains(n)).boxed()
				.collect(Collectors.toList());

		System.out.println(missing);

		for (int i = min; i < max; i++) {
			if (!existing.contains(i)) {
				System.out.println(i);
			}
		}
	}
}
