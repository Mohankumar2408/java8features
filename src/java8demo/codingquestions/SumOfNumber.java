package java8demo.codingquestions;

import java.util.stream.IntStream;

public class SumOfNumber {
	public static void main(String[] args) {
		int number = 1234523;
		IntStream stream = String.valueOf(number).chars();

		int sum = stream.map(Character::getNumericValue).sum();

		System.out.println(sum);
	}
}
