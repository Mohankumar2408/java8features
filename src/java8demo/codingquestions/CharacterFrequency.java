package java8demo.codingquestions;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CharacterFrequency {
	
	public static void main(String[] args) {
		
		String input = "programming";
		
		IntStream stream = input.chars();
		
		Stream<Character> characterStream = stream.mapToObj(c -> (char)c);
		
		Map<Character, Long> map = characterStream
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
//		Map<Character, Long> map = new HashMap<>();
//
//		for (char c : input.toCharArray()) {
//		    map.put(c, map.getOrDefault(c, 0L) + 1);
//		}
		
		System.out.println(map);
	}
}
