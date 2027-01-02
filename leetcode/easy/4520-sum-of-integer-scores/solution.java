class Solution {
    int sum(int arr[],int sum1,int k){
         sum1=0;
        HashMap<Integer,Integer> fr=new HashMap<>();
        Set<Integer> set=new HashSet<>();
        while(arr[k] != 0){
            int j=arr[k]%10;
            set.add(j);
            fr.put(j,fr.getOrDefault(j,0)+1);
            arr[k]/=10;
        }
        List<Integer> ar = new ArrayList<>(set);
        
        for(int i=0;i<ar.size();i++){
            if(fr.get(ar.get(i)) >= 2){
                sum1+=ar.get(i)*fr.get(ar.get(i));
            }
        }
        return sum1;
    }
    public int scoresSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int k=sum(nums,sum,i);
            sum+=k;
        }
        return sum;
    }
}