class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        Map<Integer,List<Integer>> stops = new HashMap<>();
        for(int i=0; i<routes.length; i++){
            for(int j:routes[i]){
                stops.putIfAbsent(j,new ArrayList<>());
                stops.get(j).add(i);
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(source);
        int count=0;
        Set<Integer> visitedStops = new HashSet<>();
        visitedStops.add(source);
        boolean[] visited = new boolean[routes.length];
        while(!q.isEmpty()){
            int s=q.size();
            for(int i=0; i<s; i++){
                int curr = q.poll();
                if(curr==target){
                    return count;
                }
                for(int bus:stops.getOrDefault(curr,Collections.emptyList())){
                    if(visited[bus]){
                        continue;
                    }
                    for(int next:routes[bus]){
                        visited[bus]=true;
                        if(!visitedStops.contains(next)){
                            visitedStops.add(next);
                            q.offer(next);
                        }
                    }
                }
            }
            count++;
        }
        return -1;
    }
}