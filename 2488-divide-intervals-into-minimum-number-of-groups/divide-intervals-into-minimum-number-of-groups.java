class Solution {
    public int minGroups(int[][] intervals) {
        int n=intervals.length;

        int[]start_times=new int [n];
        int[] end_times=new int [n];

        //Start&end times
        for(int i=0;i<n;i++){
            start_times[i]=intervals[i][0];
            end_times[i]=intervals[i][1];
        }

        //SORT
        Arrays.sort(start_times);
        Arrays.sort(end_times);

        int end_ptr=0,grp_count=0;

        //
        for(int start:start_times){
            if(start>end_times[end_ptr]){
                end_ptr++;                       
            }else{
                grp_count++;
            }
        }
        return grp_count;
        
    }
}