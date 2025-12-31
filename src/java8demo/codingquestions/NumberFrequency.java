package java8demo.codingquestions;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NumberFrequency {

	public static void main(String[] args) {
		int[] numbers = { 10, 20, 30, 20, 10 };

		Map<Integer, Long> map = Arrays.stream(numbers).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
//		Map<Integer, Integer> map = new HashMap<>();
//		
//		for(int n: numbers) {
//			map.put(n, map.getOrDefault(n, 0) + 1);
//		}
		
		System.out.println(map);
	}
}
