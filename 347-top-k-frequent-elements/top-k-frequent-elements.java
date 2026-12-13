class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Pair>pq=new PriorityQueue<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        int[] ans=new int[k];
        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(int key : map.keySet()){
            pq.add(new Pair(key,map.get(key)));
            if(pq.size()>k) pq.remove();
        }
        for(int i=0; i<k; i++){
            ans[i]=pq.remove().val;
        }
        return ans;
    }
}
class Pair implements Comparable<Pair>{
    int val;
    int freq;
    public Pair(int val,int freq){
        this.freq=freq;
        this.val=val;
    }
    public int compareTo(Pair p){
        if(p.freq==this.freq) return this.val-p.val;
        return this.freq-p.freq;
    }
}