class LRUCache {
    
    class Node{
        int key, val;
        Node next, prev;
        Node(int key, int val){
            this.key=key;
            this.val=val;
        }
    }

    private final int capacity;
    private final Map<Integer,Node> map;
    private final Node head, tail;
    
    private Node extractListNode(int key){
        if(map.containsKey(key)){
            Node node = map.get(key);
            Node right = node.next, left=node.prev;
            if(right != null) right.prev=left;
            if(left != null) left.next=right;
            return node;
        }
        return null;
    }

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1,-1);
        this.tail = new Node(-1,-1);
        this.head.next=this.tail;
        this.tail.prev=this.head;
    }

    private void addFront(Node node){
        Node temp = head.next;
        head.next=node;
        node.next=temp;
        temp.prev=node;
        node.prev=head;
    }

    public int get(int key) {
        if(map.containsKey(key)){
            Node node = extractListNode(key);
            addFront(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=extractListNode(key);
            node.val=value;
            addFront(node);
        } 
        else{
            if(map.size()==capacity){
                Node node = extractListNode(tail.prev.key);
                map.remove(node.key);
            }
            Node node = new Node(-1,-1);
            node.val = value;
            node.key = key;
            addFront(node);
            map.put(key,node);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */