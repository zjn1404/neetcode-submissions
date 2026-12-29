class Solution {
    int preRemoved = -1;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        calculate(candidates, target, 0, res, list);

        return res;
    }

    private void calculate(int[] candidates, int target, int index, List<List<Integer>> res, List<Integer> list) {
        if (target == 0) {
            res.add(new ArrayList<>(list));
            return;
        }

        if (target < 0) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            if (i > 0 && candidates[i] == preRemoved) {
                continue;
            }

            list.add(candidates[i]);
            calculate(candidates, target - candidates[i], i + 1, res, list);
            preRemoved = list.remove(list.size() - 1);
        }
    }
}