/*unerstand:
input: array,integer
output: array

edge cases:
real numbers? yes
[]->no
k<= unique elements? yes

match: 
frequency map/hahsmap
bucket sort


plan:

array of length n+1
hashmap key=nums[i] value=amount of times nums[i] appeard in nums
and a arraylist because that number can be tied
length=6
nums[i] at index 3 because it appeared 3 times in array
array 1-n+1(to avoid 0)

# create hashmap (freqpMap)
#create an array of n+1
#populate the array
# get k amount of elments from right to left  
*/


class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freqMap = new HashMap<>();
        int i;
        for( i=0;i<nums.length;++i){
          freqMap.put(nums[i],freqMap.getOrDefault(nums[i],0)+1); 
        }
        List<Integer>[] bucketSort = new List[nums.length+1];
        for(i=0;i<bucketSort.length;++i){
            bucketSort[i]= new ArrayList<Integer>();
        }

        for(Map.Entry<Integer,Integer> entry :freqMap.entrySet() ){
               bucketSort[entry.getValue()].add(entry.getKey()); 
        }

        int[] output = new int[k];
        int counter=0;
        for(i=bucketSort.length-1;bucketSort.length>i;--i){      
            for(int j: bucketSort[i]){
                output[counter++]=j;
            }
            
            if(counter==k)
                return output;
        }

        return output;

    }
}
