package practice;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMp1<K,V> {

    class Pair{
        K key;
        V value;
        Pair(K key, V value){
            this.key=key;
            this.value=value;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "key=" + key +
                    ", value=" + value +
                    '}';
        }
    }

    int size;
    private LinkedList<Pair>[] bucket;

    public HashMp1(){
        int size=0;
        initBucket(2);
    }

    private void initBucket(int capacity){
        bucket=new LinkedList[capacity];
        for(int i=0;i<capacity;i++){
            bucket[i]=new LinkedList<>();
        }
    }

    private int hashFunction(K key){
        if(key==null)return 0;
        int hashCode=key.hashCode();
        return Math.abs(hashCode)% bucket.length;
    }

    private int getIndexWithinBucket(K key, int bi){
        int di=0;
        for(Pair pair : bucket[bi]){
            if(pair.key.equals(key)){
                return di;
            }
            di++;
        }
        return -1;
    }

    public void put(K key, V value){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);

        if(di!=-1){
//            Key is available update the existing value.
            bucket[bi].get(di).value=value;
        }else{
//            Key is not available
            bucket[bi].add(new Pair(key,value));
            size++;

//        Check for the load factor.
            double loadFactor=size*1.0/bucket.length;
            if(loadFactor>0.75){
                rehash();
            }
        }
    }

    private void rehash(){
        LinkedList<Pair>[] oldBucket=bucket;
        initBucket(oldBucket.length*2);
        size=0;
        for(LinkedList<Pair> chain: oldBucket){
            for(Pair pair : chain){
                put(pair.key,pair.value);
            }
        }
    }

    public V get(K key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);
        if(di!=-1){
            return bucket[bi].get(di).value;
        }
        return null;
    }

    public boolean containsKey(K key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);
        return di!=-1;
    }

    public V remove(K key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);
        if(di!=-1){
            V removed=bucket[bi].get(di).value;
            bucket[bi].remove(di);
            size--;
            return removed;
        }
        return null;
    }

    public ArrayList<K> getKeys(){
        ArrayList<K> keys=new ArrayList<>();
        for(LinkedList<Pair> chain : bucket){
            for(Pair pair : chain){
                keys.add(pair.key);
            }
        }
        return keys;
    }

    public ArrayList<V> getValues(){
        ArrayList<V> values=new ArrayList<>();
        for(LinkedList<Pair> chain : bucket){
            for(Pair pair : chain){
                values.add(pair.value);
            }
        }
        return values;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getBucketLength(){
        return bucket.length;
    }

    static void main(String[] args) {
        HashMp1<Integer,Integer> map=new HashMp1<>();
//        System.out.println(map.isEmpty());
        System.out.println(map.getBucketLength()+"::"+map.size());
        map.put(1,100);
        System.out.println(map.getBucketLength()+"::"+map.size());
        map.put(2,200);
        System.out.println(map.getBucketLength()+"::"+map.size());
        map.put(3,300);
        System.out.println(map.getBucketLength()+"::"+map.size());
        map.put(4,400);
        System.out.println(map.getBucketLength()+"::"+map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.size);
        System.out.println(map.get(1));
        System.out.println(map.remove(1));
        System.out.println(map.getBucketLength()+"::"+map.size());
        System.out.println(map.size);
        System.out.println(map.remove(2));
        System.out.println(map.getBucketLength()+"::"+map.size());
        System.out.println(map.size);

    }
}
