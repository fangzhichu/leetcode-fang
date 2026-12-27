import java.util.LinkedList;

class Pair {
    int key;
    int val;
    Pair (int k, int v) {
        key = k;
        val = v;
    }
}

class MyHashMap {
    private static final int BASE = 769;
    private LinkedList<Pair>[] data;

    public MyHashMap() {
        data = new LinkedList[BASE];  
        for (int i = 0; i < BASE; i++) {
            data[i] = new LinkedList<>();
        }  
    }
    
    public void put(int key, int value) {
        int h = hash(key);
        LinkedList<Pair> list = data[h];
        for (Pair p : list) {
            if (p.key == key) {
                p.val = value;
                return;
            }
        }
        list.add(new Pair(key, value));
    }
    
    public int get(int key) {
        int h = hash(key);
        LinkedList<Pair> list = data[h];
        for (Pair p : list) {
            if (p.key == key) {
                return p.val;
            }
        }
        return -1;
    }
    
    public void remove(int key) {
        int h = hash(key);
        LinkedList<Pair> list = data[h];
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).key == key) {
                list.remove(i);
                return;
            }
        }
    }

    private int hash(int key) {
        return key % BASE;
    }
}