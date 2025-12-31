package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;

public class LastElement {
	public static void main(String[] args) {
		List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four");
		String lastElement = listOfStrings.stream().skip(listOfStrings.size() - 1).findFirst().get();
		System.out.println(lastElement);
	}
}
