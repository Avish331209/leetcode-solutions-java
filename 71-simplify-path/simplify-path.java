class Solution {
    public String simplifyPath(String path) {
        Stack<String> st=new Stack<>();
        String a[]=path.split("/");
        for(int i=0;i<a.length;i++){
            if(a[i].equals("") || a[i].equals(".")){
                continue;
            }
            else if(a[i].equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else{
                st.push(a[i]);
            }
        }

        String result="";
        while(!st.isEmpty()){
            result="/"+st.pop()+result;
        }
        if(result.equals("")){
            return "/";
        }
        return result;
    }
}