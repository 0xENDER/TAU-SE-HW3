package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		HashMap<Character, HashMap<String, Integer>> mappings = new HashMap<>();
		HashMap<Character, Integer> maxMappingCount = new HashMap<>();

		// Visit each collection
		for (final Map<Character, Set<String>> map : mapsList) {
			for (final Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				// Handle first-time visits
				final Character chr = entry.getKey();
				if (!mappings.containsKey(chr)) {
					mappings.put(chr, new HashMap<>());
					maxMappingCount.put(chr, 0);
				}
				HashMap<String, Integer> innerMap = mappings.get(chr);
				int maxCount = maxMappingCount.get(chr);

				// Handle each letter separately
				for (final String str : entry.getValue()) {
					// Handle first-time visits
					if (!innerMap.containsKey(str)) {
						innerMap.put(str, 0);
					}
					int newCount = innerMap.get(str) + 1;

					// Handle auxillary & max count maintenance
					innerMap.put(str, newCount);
					if (newCount > maxCount) {
						maxCount = newCount;
					}
				}
				maxMappingCount.put(chr, maxCount);
			}
		}

		return maxMappingCount;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> list = new ArrayList<>(lst);
		Collections.sort(list, (a, b) -> {
			if (a % p == b % p) {
				return 0; // List<>.sort is stable!
			}
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		});
		return list;
	}
}
