class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color, -1);
        
        for(int i = 0; i < graph.length; i++){
            if(color[i] == -1){
                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                color[i] = 0;
                while(!q.isEmpty()){
                    int curr = q.poll();
                    for(int c : graph[curr]){
                        if(color[c] == -1){
                            color[c] = 1-color[curr];
                            q.add(c);
                        }else if(color[c] == color[curr]) return false;
                    }
                }
            }
        }
        return true;
    }
}