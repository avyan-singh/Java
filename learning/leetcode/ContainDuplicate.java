package NeetCode150;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

public class ContainDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { 1, 2, 3, 4 };
//	System.out.println(bf(nums));
//		System.out.println(sorting(nums));
		System.out.println(Hashset(nums));
	}

//	Brute force(inefficient way)
	public static boolean bf(int[] nums) {
		for (int i = 0; i < nums.length - 1; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] == nums[j]) {
					return true;
				}
			}
		}
		return false;
	}

//	Better Way
	public static boolean sorting(int[] nums) {
		Arrays.sort(nums);
		for (int i = 0; i < nums.length - 1; i++) {
			if (nums[i] == nums[i + 1]) {
				return true;
			}
		}
		return false;
	}

	public static boolean Hashset(int[] nums) {
		Set<Integer> hashset = new HashSet<>();
		for (int num : nums) {
			if (hashset.contains(num)) {
				return true;
			}
			hashset.add(num);
		}
		return false;
	}
}
