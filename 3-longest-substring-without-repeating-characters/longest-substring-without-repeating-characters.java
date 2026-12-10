class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        for(int i=0;i<s.length();i++){
            boolean bool[]=new boolean[255];
            int count=0;
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(bool[ch]){
                    break;
                }
                bool[ch]=true;
                count++;
            }
            if(count>max){
                max=count;
            }
        }
        return max;
    }
}