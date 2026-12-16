package com.ankurmaurya.greedy.twopointers;

import java.util.Arrays;

import com.ankurmaurya.greedy.utility.Utilities;


/*
 * 
 * Maximize Sum Of Array After K Negations
 * 
 * Type : Easy 
 * 
 * (Should be Medium)
 * 
 * 
 * Given an integer array nums and an integer k, modify the array in the following way:
 *  . choose an index i and replace nums[i] with -nums[i].
 * 
 * You should apply this process exactly k times. You may choose the same index i multiple times.
 *  
 * Return the largest possible sum of the array after modifying it in this way.
 * 
 * 
 * 
 * Example 1:
	Input: nums = [4,2,3], k = 1
	Output: 5
	Explanation: Choose index 1 and nums becomes [4,-2,3].
	
   Example 2:
	Input: nums = [3,-1,0,2], k = 3
	Output: 6
	Explanation: Choose indices (1, 2, 2) and nums becomes [3,1,0,2].

   Example 3:
	Input: nums = [2,-3,-1,5,-4], k = 2
	Output: 13
	Explanation: Choose indices (1, 4) and nums becomes [2,3,-1,5,4].
 * 
 * 
 * 
 * 
 * Constraints:
 *  1 <= nums.length <= 10power4
 *  -100 <= nums[i] <= 100
 *  1 <= k <= 10power4
 *
 *
 *
 * Solution : 
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 * 
 *  It is categorized as easy and looking at the problem the first greedy approach comes is to sort the array in non-decreasing order 
 *  and flip all the negatives first till k times, but for various testcases it fails because if 0 is there in the array then 
 *  flipping 0 will have no effect on the answer and will consume all the k times process. 
 *  But we have to handle the case of all the negatives, all the positives and mix of both the negatives and positives.
 *  
 *  The best greedy approach to solve this problem is to first sort the array in non-decreasing order then use two pointers technique 
 *  to compare the two extremes for max value if absolute value of negative is greater than positive, we can process to flip the negative 
 *  to positive and add to our Sum and move ahead the left pointer and similarly doing this we will be left with the smallest element which 
 *  then we can process to flip to remained k times and add that flipped value to the sum which will help to achieve the maximum Sum after k flips. 
 *  Here Greedy approach gives us the optimal solution because at every iteration we are comparing the absolute value of two elements and choosing 
 *  the largest while flipping the negative with max absolute value.
 * 
 * 
 * 
 */


public class MaximizeSumOfArrayAfterKNegations {

	public static void main(String[] args) {
		
		solution(new int[]{5,0,-5,3,-3,2,0}, 7, 18);
		solution(new int[]{1,3,2,6,7,9}, 3, 26);
		solution(new int[]{-8,3,-5,-3,-5,-2}, 6, 22);
		solution(new int[]{-8,3,-5,-3,-5,-2}, 5, 26);
		solution(new int[]{-4,-2,-3}, 4, 5);
		solution(new int[]{-4,-2,-3}, 3, 9);
		solution(new int[]{5,6,9,-3,3}, 2, 20);
		solution(new int[]{5,6,9,-3,3}, 3, 26);
		solution(new int[]{3,-1,0,2}, 3, 6);
		solution(new int[]{3,-1,0,2}, 2, 6);
		solution(new int[]{3,-1,0,2}, 1, 6);
		solution(new int[]{2,-3,-1,5,-4}, 2, 13);
		solution(new int[]{4,2,3}, 1, 5);
		solution(new int[]{-5,-4,-3,-2,-1,3,4,5}, 7, 27);
		solution(new int[]{-5,-4,-3,-2,-1,3,4,5}, 8, 25);
		
	}
	
	
	public static void solution(int[] nums, int k, int answer) {
		System.out.print("Input : ");
		Utilities.printElements(nums);
		System.out.println("K : " + k);
		int result = largestSumAfterKNegations(nums, k);
		System.out.println("Result   : " + result);
		System.out.println("Expected : " + answer);
		System.out.println("Assert   : " + (result == answer));
		System.out.println();
	}
	
	
	//Sorting + Maths
	public static int largestSumAfterKNegations(int[] nums, int k) {
		Arrays.sort(nums);
		
		int index = 0;
		while(index < nums.length && nums[index]<0 && k>0) {
			nums[index] *= -1;
			index++;
			k--;
		}
		
		if(k%2 == 1) {
			Arrays.sort(nums);
			nums[0] *= -1;
		}
		
		int sum = 0;
		for(int num : nums) {
			sum += num;
		}
		return sum;
	}
	
	
	//Sorting + Two Pointer
	public static int largestSumAfterKNegations_Complex_Code(int[] nums, int k) {
        Arrays.sort(nums);

        int kProcess = k;
        int sum = 0;
        int left = 0;
        int right = nums.length-1;
        while(left < right) {
          if(nums[left]<0 && nums[right]<0) {
        	  if(kProcess > 0) {
        		  sum += -1*nums[left];
        		  kProcess--;
        		  left++; 
        	  }
        	  else {
        		  sum += nums[right];
        		  right--;  
        	  }
          }
          else if(nums[left]<0 && nums[right]>=0) {
        	  if(Math.abs(nums[left]) > nums[right] && kProcess > 0) {
        		  sum += -1*nums[left];
        		  kProcess--;
        		  left++; 
        	  } else {
        		  sum += nums[right];
        		  right--; 
        	  }
          }
          else if(nums[left]>=0 && nums[right]>0) {
        	  sum += nums[right];
    		  right--; 
          }
          else if(nums[left]==0 && nums[right]==0) {
        	 break; 
          }
        }

        while(kProcess > 0) {
        	nums[left] = -1*nums[left];
			kProcess--;
        }
        sum += nums[left];

        return sum;
    }
	
}

