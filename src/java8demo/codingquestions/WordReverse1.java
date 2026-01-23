package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WordReverse1 {
	public static void main(String[] args) {
		String s1 = "Java is Good!";

		String[] words = s1.split(" ");

		List<String> reverseWords = Arrays.stream(words).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.toList());
		
		System.out.println(reverseWords);
		
		String s = "Good Evening";

		String reverseWord = Arrays.stream(s.split(" ")).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.joining(" "));

		System.out.println(reverseWord);

	}
}
