class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> fr=new HashMap<>();
        int count=0;
        for(int i=0;i<arr.length;i++){
            fr.put(arr[i],fr.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            
            if(fr.get(arr[i])==1){
                count++;
                }
                
                if(count == k){
                    return arr[i];
          
                    
                    }
            }
         return "";
    }
}