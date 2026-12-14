class LRUCache {
    
    class DLL{
        int key, val;
        DLL next, prev;
        DLL(int key, int val){
            this.key=key;
            this.val=val;
        }
    }

    private final int capacity;
    private final Map<Integer,DLL> map;
    private final DLL head, tail;
    
    private DLL extractListNode(int key){
        if(map.containsKey(key)){
            DLL node = map.get(key);
            DLL right = node.next, left=node.prev;
            if(right != null) right.prev=left;
            if(left != null) left.next=right;
            return node;
        }
        return null;
    }

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.map = new HashMap<>();
        this.head = new DLL(-1,-1);
        this.tail = new DLL(-1,-1);
        this.head.next=this.tail;
        this.tail.prev=this.head;
    }

    private void addFront(DLL node){
        DLL temp = head.next;
        head.next=node;
        node.next=temp;
        temp.prev=node;
        node.prev=head;
    }

    public int get(int key) {
        if(map.containsKey(key)){
            DLL node = extractListNode(key);
            addFront(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            DLL node=extractListNode(key);
            node.val=value;
            addFront(node);
        } 
        else{
            if(map.size()==capacity){
                DLL node = extractListNode(tail.prev.key);
                map.remove(node.key);
            }
            DLL node = new DLL(-1,-1);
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