package NeetCode150;

import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { 1, 2, 3, 4, 5, 6 };
		int target = 10;
		System.out.println(Arrays.toString(bf(nums, target)));
		System.out.println(Arrays.toString(hashmap(nums, target)));
	}

	public static int[] bf(int[] nums, int target) {
		for (int i = 0; i < nums.length - 1; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					return new int[] { i, j };
				}
			}
		}
		return null;
	}

	public static int[] hashmap(int[] nums, int target) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < nums.length; i++) {
			int comp = target - nums[i];
			if (map.containsKey(comp)) {
				return new int[] { map.get(comp), i };
			}
			map.put(nums[i], i);

		}
		return null;
	}
}
