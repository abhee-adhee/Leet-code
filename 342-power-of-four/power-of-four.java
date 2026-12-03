class Solution {
    public boolean isPowerOfFour(int n) {
        int count=0;
        if(n<0) return false;
        String s=Integer.toBinaryString(n);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                count++;
            }
        }
        if(count == 1 && n%3==1){
                return true;
            }
        return false;
    }
}