package java8demo.codingquestions;

import java.util.Arrays;
import java.util.List;

public class MoveDuplicateLast {
	public static void main(String[] args) {
		int[] arr = {1,2,4,1,2,5,6,8,3};
		
//		Set<Integer> unique = new HashSet<>();
//		
//		int index=0;
//		
//		for(int n: arr) {
//			if(unique.add(arr[n])) {
//				index++;
//			}
//		}
//		
//		while(index<arr.length) {
//			arr[index++] = 0;
//		}
//		
//		System.out.println(Arrays.toString(arr));
		
		int[] result = new int[arr.length];
		System.out.println(Arrays.toString(result));
		List<Integer> unique =
		        Arrays.stream(arr)
		              .distinct()
		              .boxed()
		              .toList();

		for (int i = 0; i < unique.size(); i++) {
		    result[i] = unique.get(i);
		}

		System.out.println(Arrays.toString(result));

	}
}
