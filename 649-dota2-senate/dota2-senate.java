class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Character> q=new LinkedList<>();
        int toBan=0;

        for(char ch:senate.toCharArray()){
            q.add(Character.toLowerCase(ch));
        }

        while(q.size()>Math.abs(toBan)){
            char ch=q.peek();

            if(toBan>0 && ch=='d'){
                q.poll();
                toBan--;
            }
            else if(toBan<0 && ch=='r'){
                q.poll();
                toBan++;
            }
            else{
                toBan+=(ch=='r')?1:-1;
                q.add(q.poll());
            }
        }

        return toBan>0?"Radiant":"Dire";
    }
}