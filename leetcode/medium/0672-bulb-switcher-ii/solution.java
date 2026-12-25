class Solution {
    public int flipLights(int n, int presses) {
        return (int)Math.pow(2,presses - 1) + n;
    }
}