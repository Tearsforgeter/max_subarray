public class MaxSubarray {
    // 最大子数组和（Kadane算法）
    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        
        int maxCurrent = nums[0];
        int maxGlobal = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            // 选择当前元素本身或与之前子数组累加
            maxCurrent = Math.max(nums[i], maxCurrent + nums[i]);
            // 更新全局最大值
            if (maxCurrent > maxGlobal) {
                maxGlobal = maxCurrent;
            }
        }
        return maxGlobal;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("最大子数组和为：" + maxSubArray(nums)); // 输出 6
    }
}