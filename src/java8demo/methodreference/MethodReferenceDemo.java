package java8demo.methodreference;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

public class MethodReferenceDemo {

	public static int addition(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {

		// 1. Method reference to a static method
		// lambda expression
		Function<Integer, Double> function = n -> Math.sqrt(n);
		System.out.println("Result -->" + function.apply(4));

		// using method reference
		Function<Integer, Double> functionMethodRef = Math::sqrt;
		System.out.println("Result -->" + functionMethodRef.apply(9));

		BiFunction<Integer, Integer, Integer> biFuntionLambda = MethodReferenceDemo::addition;
		System.out.println(biFuntionLambda.apply(30, 50));

		List<String> fruits = new ArrayList<>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("apple");
		
		Function<List<String>, Set<String>> functionList = fruitList -> new HashSet<>(fruitList);
		System.out.println(functionList.apply(fruits));
		
		Function<List<String>, Set<String>> functionListMethodRefer = HashSet::new;
		System.out.println(functionListMethodRefer.apply(fruits));
	}
}
