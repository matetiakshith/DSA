class Solution {
     static int findSum(int sum,int num){
        int k=0;
        while(num != 0){
            k=num%10;
            sum+=k;
            num/=10;
        }
        return sum;
    }
    
    public static int addDigits(int num) {
        if(num>=0 && num<=9)
            return num;
        int sum=0;
        while(num >= 10){
            sum=findSum(0,num);
            num=sum;
        }
        return sum;
    }
}