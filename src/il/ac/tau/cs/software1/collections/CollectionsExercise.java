package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
- @pre: mapsList != null && mapsList.size() > 0
- @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		HashMap<Character, HashMap<String, Integer>> allCounts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (!allCounts.containsKey(c)) {
					allCounts.put(c, new HashMap<>());
				}

				HashMap<String, Integer> charCounts = allCounts.get(c);
				for (String s : dict.get(c)) {
					if (!charCounts.containsKey(s)) {
						charCounts.put(s, 1);
					} else {
						charCounts.put(s, charCounts.get(s) + 1);
					}
				}
			}
		}

		HashMap<Character, Integer> ans = new HashMap<>();
		for (Character c : allCounts.keySet()) {
			int max = 0;
			for (int val : allCounts.get(c).values()) {
				if (val > max) {
					max = val;
				}
			}
			ans.put(c, max);
		}

		return ans;
	}

	/*
- @pre: p is a prime number
- @pre: the numbers in lst are not negative
- @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);

		Comparator<Integer> weirdComparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				double cosA = Math.cos(a % p);
				double cosB = Math.cos(b % p);

				if (cosA < cosB) {
					return -1;
				}
				if (cosA > cosB) {
					return 1;
				}
				return 0;
			}
		};

		Collections.sort(sorted, weirdComparator);
		return sorted;
	}
}