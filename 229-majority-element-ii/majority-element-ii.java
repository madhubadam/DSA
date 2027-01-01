class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<Integer>li=new ArrayList<>();
        for(int i:map.keySet()){
            if(map.get(i)>n/3){
                li.add(i);
            }
        }
        return li;
        
    }
}