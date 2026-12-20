class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // My solution
    //     HashMap<Integer,Integer> map= new HashMap<>();
    //     for (int i:nums){
    //         map.put(i,map.getOrDefault(i,0)+1);
    //     }
    //    List<Integer> list= new ArrayList<>();


    //   while(k!=0){
    //   int max=Integer.MIN_VALUE;
    //  int maxKey=0;
    //   for(int i:map.keySet()){
    //     if(map.get(i)>max){
    //     max=map.get(i);
    //     maxKey=i;
    //     }
    //   }
    //   list.add(maxKey);
    //   map.remove(maxKey);
    //   k--;
    //   }

    //   int [] ans = new int[list.size()];
    //   for(int i=0;i<list.size();i++){
    //     ans[i]=list.get(i);
    //   }

    //   return ans;
      
  //optimal Solution

  List<Integer>[]bucket = new ArrayList[nums.length+1];
  HashMap<Integer,Integer> map= new HashMap<>();
  for(int i:nums){
    map.put(i,map.getOrDefault(i,0)+1);

  }
  for(int key:map.keySet())
  {
    int freq=map.get(key);
    if(bucket[freq]==null){
        bucket[freq]=new ArrayList<>();

    }
    bucket[freq].add(key);
  }
  int counter=0;
  int []res = new int[k];
  for(int i =bucket.length-1;i>=0 && counter<k;i--){
    if(bucket[i]!=null){
        for(Integer n:bucket[i]){
            res[counter]=n;
            counter++;
        }
    }
  }
  return res;


    }
}
