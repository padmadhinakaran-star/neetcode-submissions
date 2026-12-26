class Solution {
    public int[] topKFrequent(int[] nums, int k) {
            // create a frequency map
            Map<Integer,Integer> freq = new HashMap<>();
            for(int num : nums){
                freq.put(num, freq.getOrDefault(num,0)+1);
            }

            //create bucket
            // why nums.length+1 bcoz it could be equal max numbers in the array
            List<Integer>[] bucket = new List[nums.length+1];

            //group the frequency
            for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
                int num = entry.getKey();
                int count = entry.getValue();
                if(bucket[count] == null){
                    bucket[count] = new ArrayList<>();
                }
                bucket[count].add(num);
            }
            // return the result
            //traverse backwards the bucket
            int index = 0;
            int[] result = new int[k];
            for(int i = bucket.length-1; i>0; i-- ) {
                if (bucket[i] != null) {
                    for (int n : bucket[i]) {
                        result[index++] = n;
                        if (index == k) {
                            return result;
                        }
                    }
                }
            }
            return null;
        }
}
