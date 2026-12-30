class Solution {
    public int minGroups(int[][] intervals) {
        int n=intervals.length;

       Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        PriorityQueue<Integer>pq=new PriorityQueue<>();

        //Start&end times
        for(int i=0;i<n;i++){
            int start_times=intervals[i][0];
            int end_times=intervals[i][1];
        

        if(!pq.isEmpty()&& pq.peek()<start_times){
            pq.poll();
        }
        pq.offer(end_times);
    }
        return pq.size();


        
    }
}