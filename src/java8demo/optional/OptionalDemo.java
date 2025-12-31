package java8demo.optional;

import java.util.Optional;

public class OptionalDemo {
	public static void main(String[] args) {
		// of, empty, ofNullable -> To create optional object

		String email = "mohankumar.sabado@gmail.com";

		Optional<Object> emptyOptional = Optional.empty();
		System.out.println(emptyOptional);

		Optional<String> ofOptional = Optional.of(email);
		System.out.println(ofOptional);

		Optional<String> stringOptional = Optional.ofNullable(null);
//		String defaultOptional = stringOptional.orElse("defaul@gmail.com");

		String defaultOptional2 = stringOptional.orElseGet(() -> "default@gmail.com");

		System.out.println(defaultOptional2);

		Optional<String> gender = Optional.of("MALE");
		Optional<String> optionalEmpty = Optional.empty();

		gender.ifPresent((s) -> System.out.println("Value of gender is " + s));
		optionalEmpty.ifPresent((s) -> System.out.println("Value of gender is " + s));

		String result = " abc ";

		if (result != null && result.contains("abc")) {
			System.out.println(result);
		}

		Optional<String> optionalStr = Optional.of(result);

		optionalStr.filter(res -> res.contains("abc"))
					.map(String::trim)
					.ifPresent((res) -> System.out.println(res));

	}
}
