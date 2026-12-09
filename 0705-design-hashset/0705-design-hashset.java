class MyHashSet {
    int size=16;
    List<Integer>[] buckets;
    public MyHashSet() {
        buckets=new LinkedList[size];
    }
    public int hash(int key){
        return key%size;
    }
    
    public void add(int key) {
        int index=hash(key);
        if(buckets[index]==null){
            buckets[index]=new LinkedList<>();
        }
        if(!buckets[index].contains(key)){
            buckets[index].add(key);
        }
    }
    
    public void remove(int key) {
        int index = hash(key);
        if (buckets[index] != null) {
            buckets[index].remove((Integer) key);
        }
    }
    
    public boolean contains(int key) {
        int index = hash(key);
        return buckets[index] != null && buckets[index].contains(key);
    }
}


-------

class MyHashSet {
    private final int[] bits = new int[31251];
    public void add(int key) {
        bits[key / 32] |= (1 << (key % 32));
    }
    public void remove(int key) {
        bits[key / 32] = bits[key / 32] & ~(1 << (key % 32));
    }
    public boolean contains(int key) {
        return (bits[key / 32] & (1 << (key % 32))) != 0;
    }
}
/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
