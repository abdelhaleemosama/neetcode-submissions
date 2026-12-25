class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums1.length;

        for (int i = 0; i < n; i++) {
            map.put(nums1[i], i);
        }

        int[] res = new int[n];

        Arrays.fill(res, -1);

        Stack<Integer> stack = new Stack<>();
        for (int num : nums2) {
            while (!stack.isEmpty() && num > stack.peek()) {
                int val = stack.pop();
                int index = map.get(val);
                res[index] = num;
            }
            if (map.containsKey(num)) {
                stack.push(num);
            }
        }

        return res;
    }
}