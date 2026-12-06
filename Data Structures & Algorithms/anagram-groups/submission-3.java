/*
input: string array
output: nested array?

edge cases:
[]->[]
a-z

match:
hashmap/array 

can we return the anagams in any order?
array of 26 a-z

key=array a=0 c=2 t=7
value=empty array
plan:
    
    #create an hashmap 
    #for loop index i
        #get the element at i 
        #turn element to character array(ca) 
        #array of fixed size 26
        #for loop iterate through element[i]
            array[ca-'a']=ca[k]
            #convert array to string and put it as key in hashmap    

*/

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> hashMap = new HashMap<>();
        

        for(int i=0;i<strs.length;++i){
             char[] element = strs[i].toCharArray();
             int[] keyArray = new int[26];
             for(Character c: element){
                keyArray[c-'a']++;
            }
            //int arrays do not have their own implemente toString class
            String key=Arrays.toString(keyArray);
            if(!hashMap.containsKey(key)){
               hashMap.put(key,new ArrayList<>());  
            }
             hashMap.get(key).add(strs[i]);
        }
        return new ArrayList(hashMap.values());
       // Char[] character = new char[26];





    }
}
