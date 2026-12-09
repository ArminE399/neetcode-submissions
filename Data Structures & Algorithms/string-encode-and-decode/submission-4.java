class Solution {
 /* i=7 
  i=o
  j=8\length=14*/
//15#Hello5#world
    public String encode(List<String> strs) {
            StringBuilder string = new StringBuilder();
            for(String word : strs){
                string.append(word.length()).append("#").append(word);
            }    
            return string.toString();
    }

    public List<String> decode(String str) {
        List<String> output= new ArrayList<>();
        int j=0,i=0;
        while(i<str.length()){
            j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
            
                int number = Integer.parseInt(str.substring(i, j));
                i=j+number+1;
                j++;
                output.add(str.substring(j,i));

            
        }
        return output;
    }
}
