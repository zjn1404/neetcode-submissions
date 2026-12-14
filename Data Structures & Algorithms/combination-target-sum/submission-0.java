class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        backtrack(candidates, target, 0, res, temp);
        return res;
    }

    private void backtrack(int[] candidates, int target, int index, List<List<Integer>> res, List<Integer> temp) {
        if (target == 0) {
            res.add(List.copyOf(temp));
            return;
        }
        
        if (target < 0) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            temp.add(candidates[i]);
            backtrack(candidates, target - candidates[i], i, res, temp);
            temp.remove(temp.size() - 1);
        }
    }
}