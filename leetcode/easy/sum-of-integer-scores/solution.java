class Solution {
    int sum(int arr[],int sum,int k){
        HashMap<Integer,Integer> fr=new HashMap<>();
        ArrayList<Integer> ar=new ArrayList<>();
        while(arr[k] != 0){
            int j=arr[k]%10;
            ar.add(j);
            fr.put(j,fr.getOrDefault(j,0)+1);
            arr[k]/=10;
        }
        
        for(int i=0;i<ar.size();i++){
            if(fr.get(ar.get(i)) >= 2){
                sum+=ar.get(i)*fr.get(ar.get(i));
            }
        }
        return sum;
    }
    public int scoresSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int k=sum(arr,sum,i);
        }
        return sum;
    }
}