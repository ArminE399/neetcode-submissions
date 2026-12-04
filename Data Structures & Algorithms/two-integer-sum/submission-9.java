/*
input: an array with two elements and a target that the sum of the two elements
=target
output=index of the two elements

edge cases:
-123 ->yes

match:
brute way force= nested loop n^2
use a array
get the difference between elements and store them in hashmap
key=target-element
value=index 
7-3=4
7-4=3 

10-4=6
10-5=5
10-6=4
plan:
    #intil a hashmap (map)
   # iterate through array (counter i)
        #diff=element[i]-target
        #if(map(diff))
            #return(map(diff),i);

evaluate:
taget -1
 nums[-8,7]
 -8-1=7
*/

class Solution {
    public int[] twoSum(int[] nums, int target) {
     Map<Integer,Integer>map = new HashMap<>();
     int different;
     for(int i=0;i<nums.length;++i){
      different=target-nums[i];
        if(map.containsKey(different))
            return new int[]{map.get(different),i};
        map.put(nums[i],i);    
     }

     return new int[2];
    }
}
