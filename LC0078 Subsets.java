class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, nums, new ArrayList<>(), result);
        return result;        
    }
    private void backtrack(int index, int[] nums, List<Integer> current, List<List<Integer>>result){
        //Store the current subset
        result.add(new ArrayList<>(current));
        //Explore available elements
        for(int i=index; i<nums.length; i++){
            //Choose the element
            current.add(nums[i]);
            //Explore further possibilities
            backtrack(i+1, nums, current, result);
            //Undo the choice
            current.remove(current.size() - 1);
        }
    }
}
