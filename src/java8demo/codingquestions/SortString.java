package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;

public class SortString {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("banana", "apple", "orange", "papaya", "orange");
		
		words.stream().sorted().forEach(System.out::println);
	}
}
