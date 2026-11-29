class Solution {
    public int removeElement(int[] nums, int val) {
        // Указатель на позицию для следующего подходящего элемента
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            // Если элемент не равен удаляемому значению, оставляем его
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        // k в итоге равно количеству оставшихся элементов
        return k;
    }
}
