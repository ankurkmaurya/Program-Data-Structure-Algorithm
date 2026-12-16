package com.ankurmaurya.prefixsum.product;

import java.util.Arrays;

import com.ankurmaurya.prefixsum.utility.Utilities;

/*
 * Product of Array Except Self
 * 
 * Type : Medium
 * 
 * 
 * Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
 * 
 * The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
 * 
 * You must write an algorithm that runs in O(n) time and without using the division operation.
 * 
 * 
 * Example 1:
	Input: nums = [1,2,3,4]
	Output: [24,12,8,6]
 * 
 * 
 * Example 2:
	Input: nums = [-1,1,0,-3,3]
	Output: [0,0,9,0,0]
 * 
 * 
 * 
 * Constraints:
 *  2 <= nums.length <= 10power5
 *  -30 <= nums[i] <= 30
 *  The input is generated such that answer[i] is guaranteed to fit in a 32-bit integer.
 *  
 *  
 *  Follow up: Can you solve the problem in O(1) extra space complexity? 
 *  (The output array does not count as extra space for space complexity analysis.)
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 * 
 * 
 */

public class ProductOfArrayExceptSelf {

	public static void main(String[] args) {
		
		solution(new int[] {1,2,3,4}, new int[] {24,12,8,6});
		solution(new int[] {-1,1,0,-3,3}, new int[] {0,0,9,0,0});
		
	}
	
	
	public static void solution(int[] nums, int[] answer) {
		System.out.print("Input - ");
		Utilities.printElements(nums);
		int[] result = productExceptSelf(nums);
		System.out.print("Result : ");
		Utilities.printElements(result);
		System.out.print("Expected : ");
		Utilities.printElements(answer);
		System.out.println("Assert : " + Arrays.equals(result, answer));
		System.out.println();
    }
	

    public static int[] productExceptSelf(int[] nums) {
        int[] prefixProduct = new int[nums.length];
        prefixProduct[0] = nums[0];
        
        for(int index=1; index<nums.length; index++) {
        	prefixProduct[index] = prefixProduct[index-1] * nums[index];
        }
        
        int runningProduct = 1;
        for(int indexBk=nums.length-1; indexBk>=0; indexBk--) {
        	prefixProduct[indexBk] = (indexBk-1<0 ? 1 : prefixProduct[indexBk-1]) * runningProduct;
        	runningProduct *= nums[indexBk];
        }
    	return prefixProduct;
    }

}
