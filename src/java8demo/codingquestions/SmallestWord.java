package java8demo.codingquestions;

import java.util.Comparator;
import java.util.stream.Stream;

public class SmallestWord {
	public static void main(String[] args) {
		String s = "Good Morning";
		String smallestWord = Stream.of(s.split(" ")).min(Comparator.comparingInt(String::length)).get();
		System.out.println(smallestWord);
	}
}
