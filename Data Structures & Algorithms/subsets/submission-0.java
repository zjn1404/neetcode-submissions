class Solution {
    int index = 0;
    public List<List<Integer>> subsets(int[] nums) {
        if (index >= nums.length) return List.of(Collections.emptyList());

        List<List<Integer>> res = new ArrayList<>();
        int num = nums[index];
        index++;
        List<List<Integer>> subList = subsets(nums);
        for (List<Integer> sl : subList) {
            List<Integer> list = new ArrayList<>();
            list.add(num);
            list.addAll(sl);
            res.add(list);
        }
        res.addAll(subList);

        return res;
    }
}