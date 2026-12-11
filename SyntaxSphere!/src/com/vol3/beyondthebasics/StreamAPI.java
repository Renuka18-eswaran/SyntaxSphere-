package com.vol3.beyondthebasics;
import java.util.*;
public class StreamAPI {
	/*
	 * STREAM API:
	 *
	 * Stream API was introduced in Java 8.
	 *
	 * It is used to process a collection of data
	 * (such as List, Set, etc.) in a simple and efficient way.
	 *
	 * It supports operations like filtering, mapping,
	 * sorting, counting, and collecting data.
	 *
	 * Important:
	 * - Stream does not store data.
	 * - Stream does not modify the original collection.
	 * - Stream operations can be performed using lambda expressions.
	 * - A stream can be used only once.
	 *
	 *
	 * TYPES OF STREAM OPERATIONS:
	 *
	 * 1. Intermediate Operations:
	 *    - These operations transform or filter the stream.
	 *    - They return another stream.
	 *    - They are lazy (executed only when a terminal operation is called).
	 *
	 *    Examples:
	 *    filter()  - Selects elements based on a condition.
	 *    map()     - Transforms each element.
	 *    sorted()  - Sorts the elements.
	 *    distinct()- Removes duplicate elements.
	 *    limit()   - Limits the number of elements.
	 *    skip()    - Skips the specified number of elements.
	 *
	 *
	 * 2. Terminal Operations:
	 *    - These operations produce the final result.
	 *    - They do not return another stream.
	 *    - They trigger the execution of intermediate operations.
	 *
	 *    Examples:
	 *    forEach() - Performs an action on each element.
	 *    count()   - Returns the number of elements.
	 *    collect() - Collects elements into a collection.
	 *    reduce()  - Combines elements into a single result.
	 *    toArray() - Converts stream elements into an array.
	 *
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Integer> numbers =new ArrayList<>();

numbers.add(45);
numbers.add(66);
numbers.add(18);
numbers.add(11);
numbers.add(21);


numbers.stream()
.filter(number -> number>30)
.map(number->number*3)
.sorted()
.forEach(number -> System.out.println(number));

}

}
