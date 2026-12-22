class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String>result=new ArrayList<>();
        result.add(words[0]);
        for(int i=0;i<words.length;i++){
            char[] current=words[i].toCharArray();
            char[] previous=result.get(result.size()-1).toCharArray();
            Arrays.sort(current);
            Arrays.sort(previous);
            if(!Arrays.equals(current,previous)){
                result.add(words[i]);
            }
        }
        return result;
        
    }
}