class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int num: nums){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        List<Integer> [] boxes = new List[nums.length + 1];
        for(int i = 0; i< boxes.length;i++){
            boxes[i]= new ArrayList<>();
        }
        for(int num: count.keySet()){
            int freq = count.get(num);
            boxes[freq].add(num);
        }
        int [] result = new int[k];
    int index = 0;
    for(int boxNum = boxes.length-1;boxNum>=1 && index<k; boxNum--){
        for(int num: boxes[boxNum]){
            result[index] = num;
             index++;
    if(index == k){
        return result;
    }
    
    }
    }
   return result;
    }
}  



