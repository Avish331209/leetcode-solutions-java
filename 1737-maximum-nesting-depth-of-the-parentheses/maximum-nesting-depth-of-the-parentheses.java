class Solution {
    public int maxDepth(String s) {
        int count=0;
        int max=0;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch=='('){
                count++;
                if(count>max){
                    max=count;
                }
            }
            else if(ch==')'){
                count--;
            }
        }
        return max;
    }
}