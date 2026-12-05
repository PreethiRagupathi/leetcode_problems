class LFUCache{
    class Node{
        int key;
        int value;
        int count;
        Node prev;
        Node next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
            this.count=1;
        }
    }
    class List{
        Node head=new Node(-1,-1);
        Node tail=new Node(-1,-1);
        int size=0;
        List(){
            head.next=tail;
            tail.prev=head;
        }
        void addNode(Node node){
            node.next=head.next;
            node.prev=head;
            head.next.prev=node;
            head.next=node;
            size++;
        }
        void removeNode(Node node){
            node.prev.next=node.next;
            node.next.prev=node.prev;
            size--;
        }
        Node removeLast(){
            if(size==0)
                return null;
            Node node=tail.prev;
            removeNode(node);
            return node;
        }
    }
    HashMap<Integer,Node> keyMap=new HashMap<>();
    HashMap<Integer,List> freqMap=new HashMap<>();
    int capacity;
    int minFreq=0;
    public LFUCache(int capacity){
        this.capacity=capacity;
    }
    private void updateFreq(Node node){
        int freq=node.count;
        List oldList=freqMap.get(freq);
        oldList.removeNode(node);
        if(freq==minFreq&&oldList.size==0)
            minFreq++;
        node.count++;
        List newList=freqMap.getOrDefault(node.count,new List());
        newList.addNode(node);
        freqMap.put(node.count,newList);
    }
    public int get(int key){
        if(!keyMap.containsKey(key))
            return -1;
        Node node=keyMap.get(key);
        updateFreq(node);
        return node.value;
    }
    public void put(int key,int value){
        if(capacity==0)
            return;
        if(keyMap.containsKey(key)){
            Node node=keyMap.get(key);
            node.value=value;
            updateFreq(node);
            return;
        }
        if(keyMap.size()==capacity){
            List list=freqMap.get(minFreq);
            Node lru=list.removeLast();
            keyMap.remove(lru.key);
        }
        Node node=new Node(key,value);
        minFreq=1;
        List list=freqMap.getOrDefault(1,new List());
        list.addNode(node);
        freqMap.put(1,list);
        keyMap.put(key,node);
    }
}
/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */