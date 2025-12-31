package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WordReverse {

	public static void main(String[] args) {
		String input = "Hello Mohankumar R";

		String[] words = input.split(" ");

		List<String> reverseWord = Arrays.stream(words).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.toList());
		
		System.out.println(reverseWord);
	}
}
