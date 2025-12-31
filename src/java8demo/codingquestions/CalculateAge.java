package java8demo.codingquestions;

import java.time.LocalDate;
import java.time.Period;

public class CalculateAge {
	public static void main(String[] args) {
		LocalDate birthDate = LocalDate.parse("1996-12-15");
		LocalDate currentDate = LocalDate.now();

		Period period = Period.between(birthDate, currentDate);

		System.out.println(period.getYears());
	}
}
