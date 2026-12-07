class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[26];
        int k = p.length();

        if(k > s.length())
            return list;

        for(int i=0;i<k;i++){
            freq[s.charAt(i)-'a']++;
            freq[p.charAt(i)-'a']--;
        }

        for(int count : freq){
            if(count != 0)
                break;
        }

        boolean valid = true;
        for(int count : freq){
            if(count != 0){
                valid = false;
                break;
            }
        }

        if(valid)
            list.add(0);

        for(int i=k;i<s.length();i++){

            freq[s.charAt(i-k)-'a']--;
            freq[s.charAt(i)-'a']++;

            valid = true;

            for(int count : freq){
                if(count != 0){
                    valid = false;
                    break;
                }
            }

            if(valid)
                list.add(i-k+1);
        }

        return list;
    }
}