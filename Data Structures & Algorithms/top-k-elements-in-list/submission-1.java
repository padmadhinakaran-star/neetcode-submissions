class Solution {
   public int[] topKFrequent(int[] nums, int k) {

            // TC - O(n) + O(mlogm)
            // SC - O(m)
            
            // create freq map
            Map<Integer,Integer> freqMap = new HashMap<>();
            for(int num : nums) {
                freqMap.put(num, freqMap.getOrDefault(num,0)+1);
            }

            // convert the map into list
            List<Map.Entry<Integer,Integer>> entries = new ArrayList<>(freqMap.entrySet());


            // sorting arraylist in decending order based on freq (value)
            entries.sort((a,b)->Integer.compare(b.getValue(),a.getValue()));

            //return k items
            int[] result = new int[k];
            for(int i=0; i<k; i++){
                result[i] = entries.get(i).getKey();
            }

            return result;
        }
}
