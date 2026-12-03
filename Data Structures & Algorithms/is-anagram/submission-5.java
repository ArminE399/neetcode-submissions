class Solution {
    public boolean isAnagram(String s, String t) {
            /*freq map*/
            
            if(s.length()!=t.length()) return false;
            Map<Character,Integer> freqMap = new HashMap<>();
            int i=0;
            for(i=0;i<s.length();++i){
                freqMap.put(s.charAt(i),freqMap.getOrDefault(s.charAt(i),0)+1);
            }

            //bbcc ccbc b=1 c=0
            for(i=0;i<t.length();++i){
                if(!freqMap.containsKey(t.charAt(i)) || freqMap.get(t.charAt(i))<=0  )   {
                    return false;
                }
                freqMap.put(t.charAt(i),freqMap.get(t.charAt(i))-1);
            }
            return true;
    }
}
