class Solution {
    public String reverseVowels(String s) {
        int n = s.length();
        int left =0;
        int right = s.length() -1;
        StringBuilder sb = new StringBuilder(s);
        String v = "aeiouAEIOU";
        while(right > left){
            if (v.indexOf(sb.charAt(left))==-1){
                left++;
            }else if (v.indexOf(sb.charAt(right))==-1){
                right--;

            }else{
                char temp = sb.charAt(left);
                sb.setCharAt(left, sb.charAt(right));
                sb.setCharAt(right, temp);

                left++;
                right--;
                
            }
                
                


            
        }
        return sb.toString();
        
    }
}