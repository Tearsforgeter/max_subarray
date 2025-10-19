/**
 * 最大子数组和求解工具类
 * 采用Kadane算法（ Kadane's Algorithm ）实现，时间复杂度O(n)，空间复杂度O(1)
 * 功能：在给定整数数组中，寻找具有最大和的连续子数组（至少包含一个元素）并返回其和
 */
public class MaxSubarray {

    /**
     * 计算最大子数组和（Kadane算法）
     * 核心思想：遍历数组时，实时维护"当前子数组的最大和"与"全局最大和"
     * 对于每个元素，判断是"从当前元素重新开始子数组"还是"加入之前的子数组"
     *
     * @param nums 输入的整数数组（可包含负数）
     * @return 最大子数组的和
     * @throws IllegalArgumentException 当输入数组为null或空数组时抛出
     */
    public static int maxSubArray(int[] nums) {
        // 校验输入合法性：避免空指针或空数组导致的逻辑错误
        if (nums == null) {
            throw new IllegalArgumentException("输入数组不能为null");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("输入数组不能为空（长度为0）");
        }

        // 初始化当前子数组的最大和为第一个元素（从第一个元素开始计算）
        int currentMax = nums[0];
        // 初始化全局最大和为第一个元素（初始状态下最大和就是第一个元素本身）
        int globalMax = nums[0];

        // 从数组第二个元素开始遍历（索引1）
        for (int i = 1; i < nums.length; i++) {
            // 关键逻辑：
            // 若"当前元素" > "当前子数组和 + 当前元素"，则放弃之前的子数组，从当前元素重新开始
            // 否则，将当前元素加入之前的子数组，延续子数组
            currentMax = Math.max(nums[i], currentMax + nums[i]);

            // 若当前子数组和超过全局最大和，则更新全局最大和
            if (currentMax > globalMax) {
                globalMax = currentMax;
            }
        }

        // 返回全局最大和（即最大子数组的和）
        return globalMax;
    }

    /**
     * 主方法：测试最大子数组和的计算
     */
    public static void main(String[] args) {
        // 测试用例1：包含正负混合的典型数组（预期结果：6，对应子数组[4,-1,2,1]）
        int[] testArray1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("测试用例1的最大子数组和为：" + maxSubArray(testArray1));

        // 测试用例2：全负数数组（预期结果：-1，对应子数组[-1]）
        int[] testArray2 = {-5, -3, -1, -4};
        System.out.println("测试用例2的最大子数组和为：" + maxSubArray(testArray2));

        // 测试用例3：单元素数组（预期结果：3）
        int[] testArray3 = {3};
        System.out.println("测试用例3的最大子数组和为：" + maxSubArray(testArray3));
    }
}