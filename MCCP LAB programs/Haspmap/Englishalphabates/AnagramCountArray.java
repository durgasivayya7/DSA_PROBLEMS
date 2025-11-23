public class AnagramCountArray {
    public static boolean areAnagrams(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if (s1.length() != s2.length()) return false;

        int[] count = new int[26];

        for (char c : s1.toCharArray()) count[c - 'a']++;
        for (char c : s2.toCharArray()) count[c - 'a']--;

        for (int i : count) {
            if (i != 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("Triangle", "Integral")); // true
    }
}
