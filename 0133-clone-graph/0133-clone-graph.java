/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Map<Node,Node> clone = new HashMap<>();
        Node _node = new Node(node.val);
        clone.put(node,_node);
        Queue<Node> q = new ArrayDeque<>();
        q.offer(node);
        while(!q.isEmpty()){
            Node curr = q.poll();
            for(Node i:curr.neighbors){
                if(!clone.containsKey(i)){
                    Node _i = new Node(i.val);
                    clone.put(i,_i);
                    q.offer(i);
                }
                clone.get(curr).neighbors.add(clone.get(i));
            }
        }
        return clone.get(node);
    }
}