class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            q.add(i);
        }

        int seconds=0;
        while(tickets[k]>0){
            int person=q.poll();
            tickets[person]--;
            seconds++;
        if(tickets[person]>0){
            q.add(person);
        }
    }
        return seconds;
    }
}
