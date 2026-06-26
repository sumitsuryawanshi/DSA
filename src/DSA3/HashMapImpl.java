package DSA3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

class Pair{
    String key;
    int value;
    public Pair(String key, int value){
        this.key=key;
        this.value=value;
    }

    @Override
    public String toString() {
        return "Pair{" +
                "key='" + key + '\'' +
                ", value=" + value +
                '}';
    }
}

public class HashMapImpl {
    private static LinkedList<Pair>[] bucket;
    private static int size;

    public HashMapImpl(int cap){
        initBucket(cap);
        size=0;
    }

    public static void initBucket(int capacity){
        bucket=new LinkedList[capacity];
        for(int i=0;i<capacity;i++){
            bucket[i]=new LinkedList<>();
        }
    }

    public static int hashFunction(String key){
        int hashCode=key.hashCode();
        return Math.abs(hashCode)%bucket.length;
    }

    public static int getIndexWithinBucket(String key, int bi){
        int di=0;//data index
        for(Pair p : bucket[bi]){
            if(p.key.equals(key)){
                return di;
            }
            di++;
        }
        return -1;
    }

    public static void put(String key, int value){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);

        if(di!=-1){
//            Key is available update the value for the existing key.
            bucket[bi].get(di).value=value;
        }else{
            bucket[bi].add(new Pair(key,value));
            size++;

//            Check the load factor.
            double lambda=size*1.0/bucket.length;
            if(lambda>0.75){
                rehash();
            }
        }
    }

    public static void rehash(){
        LinkedList<Pair>[] old=bucket;
        initBucket(old.length*2);
        size=0;
        for(LinkedList<Pair> chain : old){
            for(Pair p : chain){
                put(p.key,p.value);
            }
        }
    }

    public static int get(String key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);

        if(di!=-1){
            return bucket[bi].get(di).value;
        }
        return -1;
    }

    public static boolean containsKey(String key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);

        if(di!=-1){
            return true;
        }
        return false;
    }

    public static int remove(String key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);

        if(di!=-1){
            int removeValue=bucket[bi].get(di).value;
            bucket[bi].remove(di);
            size--;
            return removeValue;
        }
        return -1;
    }

    public static ArrayList<String> keySey(){
        ArrayList<String> keys=new ArrayList<>();
        for(LinkedList<Pair> chain : bucket){
            for(Pair p : chain){
                keys.add(p.key);
            }
        }
        return keys;
    }

    public static int size(){
        return size;
    }

    public static boolean isEmpty(){
        return size==0;
    }

    static void main(String[] args) {
        System.out.println("Main");
        HashMapImpl map=new HashMapImpl(2);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());
        map.put("A",100);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("B",200);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("C",300);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("D",400);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("1",500);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("2",600);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

        map.put("3",700);
        System.out.println(Arrays.toString(Arrays.stream(bucket).toArray()));
        System.out.println(bucket.length+":"+size());

//        System.out.println(map.get("Japan"));
    }
}
