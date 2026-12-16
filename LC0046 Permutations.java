class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current =new ArrayList<>();
        backtrack(nums,current,result);
        return result;
    }
    public void backtrack(int[] nums, List<Integer> current,List<List<Integer>> result){
        //Base Case
        if(current.size() == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        //Try every element
        for(int i =0;i<nums.length;i++){
            //Skip already selected elements
            if(current.contains(nums[i])){
                continue;
            }
            //Choose
            current.add(nums[i]);
            //Explore
            backtrack(nums,current,result);
            //Undo the choice
            current.remove(current.size()-1);
        }
    }
}
