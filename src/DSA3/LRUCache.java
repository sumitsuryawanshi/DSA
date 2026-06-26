package DSA3;

import java.util.HashMap;



public class LRUCache {

    static class Node{
        int key,value;
        Node prev;
        Node next;
        public Node(int key, int value){
            this.key=key;
            this.value=value;
        }
    }

    static int capacity;
    static HashMap<Integer,Node> cache;
    static Node head,tail;

    public LRUCache(int capacity){
        this.capacity=capacity;
        cache=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }

    public static int get(int key){
        if(!cache.containsKey(key)){
            return -1;
        }
        Node node=cache.get(key);
        removeNode(node);
        addToFront(node);
        return node.value;
    }

    public static void put(int key, int value){
        if(cache.containsKey(key)){
            Node node=cache.get(key);
            node.value=value;
            removeNode(node);
            addToFront(node);
        }else{
            Node newNode=new Node(key,value);
            cache.put(key,newNode);
            addToFront(newNode);
            if(cache.size()>capacity){
                Node lruNode=tail.prev;
                removeNode(lruNode);
                cache.remove(lruNode.key);
            }
        }
    }

    public static void removeNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    public static void addToFront(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;
    }

    public static void printCache() {
        System.out.print("Cache (MRU -> LRU): [");
        Node current = head.next;
        while (current != tail) {
            System.out.print("(" + current.key + "," + current.value + ")");
            if (current.next != tail) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("]");
        System.out.println("Size: " + cache.size() + "/" + capacity);
        System.out.println();
    }

    static void main() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);
        printCache();
        System.out.println(cache.get(1));    // returns 1
        printCache();

        cache.put(3, 3);                     // evicts key 2
        printCache();
        System.out.println(cache.get(2));    // returns -1 (not found)
        printCache();

        cache.put(4, 4);                     // evicts key 1
        printCache();
        System.out.println(cache.get(1));    // returns -1 (not found)
        printCache();
        System.out.println(cache.get(3));    // returns 3
        printCache();
        System.out.println(cache.get(4));    // returns 4
        printCache();
    }
}
