class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String >> boxes = new HashMap<>();
        for(String word : strs){
            char[] letters = word.toCharArray();
            Arrays.sort(letters);

            String label = new String(letters);
            if(!boxes.containsKey(label)){
                boxes.put(label, new ArrayList<>());
            }
            boxes.get(label).add(word);
        }
        return new ArrayList<>(boxes.values());
    }
}
