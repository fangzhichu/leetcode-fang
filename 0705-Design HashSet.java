import java.util.LinkedList;

class MyHashSet {
    private static final int BASE = 769;
    private LinkedList[] data;

    public MyHashSet() {
        data = new LinkedList[BASE];
        for (int i = 0; i < BASE; i++) {
            data[i] = new LinkedList<Integer>();
        }    
    }
    
    public void add(int key) {
        int h = hash(key);
        LinkedList<Integer> list = data[h];
        if (!list.contains(key)) {
            list.add(key);
        }
    }
    
    public void remove(int key) {
        int h = hash(key);
        LinkedList<Integer> list = data[h];
        list.remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        int h = hash(key);
        return data[h].contains(key);
    }


    private int hash(int key) {
        return key % BASE;
    }
}