package NeetCode150;

public class IsAnagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "cat";
		String t = "act";

	}

	public static boolean anangram(String s, String t) {
		int[] arr = new int[26];
		if (s.length() != t.length()) {
			return false;
		}
		for (int i = 0; i < s.length(); i++) {
			arr[s.charAt(i) - 'a']++;
			arr[t.charAt(i) - 'a']--;
		}
		for (int count : arr) {
			if (count != 0) {
				return false;
			}
		}
		return true;
	}
}