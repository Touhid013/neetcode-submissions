class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //n1+n2+n3=0 therefore n2+n3=-n1
        if(nums.length<3){
            return null;
        }
        Arrays.sort(nums);
        List<List<Integer>> res= new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if( i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int n=nums[i];
            int target=-n;
            twoSum(nums,i+1,target,res);
        }
        return res;
    }
    public void twoSum(int[] arr,int i,int target,List<List<Integer>> res){
        int j=arr.length-1;
       
        while(i<j){
            if(arr[i]+arr[j]>target){
                j--;
            }else if(arr[i]+arr[j]<target){
                  i++;
            }
            else{
                 List<Integer> list= new ArrayList<>();
                while(i<j && arr[i]==arr[i+1]) i++;
                while(i<j && arr[j]==arr[j-1]) j--;

                list.add(-target);
                list.add(arr[i]);
                list.add(arr[j]);
                 res.add(list);
                 i++;
                 j--;
            }
        }
       
    }
}
