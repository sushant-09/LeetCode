class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> res= new ArrayList<>();
        int [] prev = intervals[0];
        for(int i=1; i<intervals.length; i++){
            int [] curr = intervals[i];
            if(prev[1] < curr[0]){
                res.add(prev);
                prev=curr;
            } else{
                prev[0]=Math.min(prev[0],curr[0]);
                prev[1]=Math.max(prev[1],curr[1]);
            }
        }
        res.add(prev);
        int[][] answer= new int[res.size()][2];
        for(int i=0; i<res.size(); i++){
            answer[i]=res.get(i);
        }
        return answer;
    }
}