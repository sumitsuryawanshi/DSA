package DSA3;


import java.util.ArrayList;
import java.util.LinkedList;

public class HashMap1 {
    private static int size;
    private static LinkedList<Pair>[] bucket;

    public HashMap1(int cap){
        initBucket(cap);
        size=0;
    }

    private static void initBucket(int cap){
        bucket=new LinkedList[cap];
        for(int i=0;i<cap;i++){
            bucket[i]=new LinkedList<>();
        }
    }

    private static int hashFunction(String key){
        int hashCode=key.hashCode();
        return Math.abs(hashCode)% bucket.length;// this is bucket index(bi)
    }

    private static int getIndexWithinBucket(String key, int bi){
        int di=0;
        for(Pair pair : bucket[bi]){
            if(pair.key.equals(key)){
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
//            Key is available update the value.
            bucket[bi].get(di).value=value;
        }else{
//            Key is not available so add new.
            bucket[bi].add(new Pair(key,value));
            size++;

//            Check for the load factor.
            double lambda=size*1.0/bucket.length;
            if(lambda>0.75){
                rehash();
            }
        }
    }

    private static void rehash(){
        LinkedList<Pair>[] oldBucket=bucket;
        initBucket(oldBucket.length*2);
        size=0;
        for(LinkedList<Pair> chain : oldBucket){
            for(Pair pair : chain){
                put(pair.key, pair.value);
            }
        }
    }

    public static int get(String key){
        int bi=hashFunction(key);
        int di=getIndexWithinBucket(key,bi);
        if(di!=-1){
//            key is available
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
            int remove= bucket[bi].get(di).value;
            bucket[bi].remove(di);
            size--;
            return remove;
        }
        return -1;
    }

    public static ArrayList<String> keySet(){
        ArrayList<String> keySet=new ArrayList<>();
        for(LinkedList<Pair> chain : bucket){
            for(Pair pair : chain){
                keySet.add(pair.key);
            }
        }
        return keySet;
    }

    public static int size(){
        return size;
    }

    public static boolean isEmpty(){
        return size==0;
    }
}
