class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> frequencyMap = new HashMap<>();
        for (String s: strs) {
            int[] frequencyArray = new int[26];
            for (Character c: s.toCharArray()) {
                frequencyArray[c - 'a'] += 1;
            }
            String frequencyTuple = Arrays.toString(frequencyArray);
            frequencyMap.putIfAbsent(frequencyTuple, new ArrayList<>());
            List<String> currentList = frequencyMap.get(frequencyTuple);
            currentList.add(s);
            frequencyMap.put(frequencyTuple, currentList);
        }
        return new ArrayList(frequencyMap.values());
    }
}
