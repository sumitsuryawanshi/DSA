package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;

public class HashMap2<K,V> {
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

    private int size;
    private LinkedList<Pair>[] bucket;

    public HashMap2(){
        size=0;
        initBucket(2);
    }

    private void initBucket(int capacity){
        bucket=new LinkedList[capacity];
        for(int i=0;i<capacity;i++){
            bucket[i]=new LinkedList<>();
        }
    }

    private int hashing(K key){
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
        int bi=hashing(key);
        int di=getIndexWithinBucket(key, bi);

        if(di!=-1){
//            Key is available.
            bucket[bi].get(di).value=value;
        }else{
            bucket[bi].add(new Pair(key,value));
            size++;

//            Load factor check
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
        for(LinkedList<Pair> chain : oldBucket){
            for(Pair pair : chain){
                put(pair.key,pair.value);
            }
        }
    }

    public V get(K key){
        int bi=hashing(key);
        int di=getIndexWithinBucket(key,bi);
        return di!=-1?bucket[bi].get(di).value:null;
    }

    public boolean containsKey(K key){
        int bi=hashing(key);
        int di=getIndexWithinBucket(key,bi);
        return di!=-1;
    }

    public V remove(K key){
        int bi=hashing(key);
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
        HashMap2<Integer,String> map=new HashMap2<>();
        System.out.println(map.isEmpty());
        map.put(1,"Sumit");
        System.out.println(map.size()+"::"+map.getBucketLength());
        map.put(2,"Patil");
        System.out.println(map.size()+"::"+map.getBucketLength());
        map.put(3,"Vishal");
        System.out.println(map.size()+"::"+map.getBucketLength());
        map.put(4,"Ram");
        System.out.println(map.size()+"::"+map.getBucketLength());
        System.out.println(map.get(3));
        System.out.println(map.getKeys());
        System.out.println(map.getValues());
        System.out.println(map.containsKey(1));
        System.out.println(Arrays.toString(map.bucket));
        System.out.println(map.remove(4));
        System.out.println(Arrays.toString(map.bucket));
    }
}
