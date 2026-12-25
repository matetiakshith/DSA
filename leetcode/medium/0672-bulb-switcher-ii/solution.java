class Solution {
    public int flipLights(int n, int presses) {
        if(n == 1 && presses==0)
            return 1;
        else if(n==1 && presses >= 1)
            return 2;
        return (int)Math.pow(2,presses - 1) + n;
    }
}