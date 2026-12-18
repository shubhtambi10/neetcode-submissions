class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, target, new ArrayList<Integer>(), result);
        return result;
    }
    public void backtrack(int[] nums, int start, int target, List<Integer> currentList, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(currentList));
            return; 
        }
        if(target < 0){
            return; 
        }
        for(int i = start; i< nums.length; i++){                 
            currentList.add(nums[i]);
            backtrack(nums, i , target-nums[i], currentList, result);
            currentList.remove(currentList.size()-1);
        }
    }
}
