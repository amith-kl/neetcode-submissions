class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> freqMapS = new HashMap<>();
        Map<Character, Integer> freqMapT = new HashMap<>();

        for (char c: s.toCharArray()) {
            freqMapS.merge(c, 1, Integer::sum);
        }
        for (char c: t.toCharArray()) {
            freqMapT.merge(c, 1, Integer::sum);
        }

        return freqMapS.equals(freqMapT);
    }
}
