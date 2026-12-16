package com.ankurmaurya.prefixsum.max.element;

import com.ankurmaurya.prefixsum.utility.Utilities;


/*
 * Maximum Value of an Ordered Triplet I
 * Type : Easy
 * 
 * Maximum Value of an Ordered Triplet II
 * Type : Medium
 * 
 * 
 * You are given a 0-indexed integer array nums.
 * Return the maximum value over all triplets of indices (i, j, k) such that i < j < k. If all such triplets have a negative value, return 0.
 * 
 * The value of a triplet of indices (i, j, k) is equal to (nums[i] - nums[j]) * nums[k].
 * 
 * 
 * Example 1:
	Input: nums = [12,6,1,2,7]
	Output: 77
	Explanation: The value of the triplet (0, 2, 4) is (nums[0] - nums[2]) * nums[4] = 77.
	It can be shown that there are no ordered triplets of indices with a value greater than 77. 
 * 
 * 
 * Example 2:
	Input: nums = [1,10,3,4,19]
	Output: 133
	Explanation: The value of the triplet (1, 2, 4) is (nums[1] - nums[2]) * nums[4] = 133.
	It can be shown that there are no ordered triplets of indices with a value greater than 133.
 * 
 * 
 * Example 3:
	Input: nums = [1,2,3]
	Output: 0
	Explanation: The only ordered triplet of indices (0, 1, 2) has a negative value of (nums[0] - nums[1]) * nums[2] = -3. 
	Hence, the answer would be 0.
 * 
 * 
 * 
 * Constraints:
 *  3 <= nums.length <= 10power5
 *  1 <= nums[i] <= 10power6
 * 
 * 
 * 
 * 
 * Solution:
 *  Prefix Solution - 
 *   Time Complexity  : O(n)
 *   Space Complexity : O(n) //For Prefix Array
 * 
 *  Greedy Solution - 
 *   Time Complexity  : O(n)
 *   Space Complexity : O(1) //For just 3 variables
 * 
 * 
 * 
 */



public class MaximumValueOfOrderedTripletOneAndTwo {

	public static void main(String[] args) {
		
		solution(new int[] {2,3,1}, 0);
		solution(new int[] {12,6,1,2,7}, 77);
		solution(new int[] {1,10,3,4,19}, 133);
		solution(new int[] {8,6,3,13,2,12,19,5,19,6,10,11,9}, 266);
		
		solution(new int[] {888206, 358855, 527734, 461505, 593345, 753201, 126791, 262520, 98254, 346686, 887690, 961450, 506029, 129226, 516613, 71491, 244767, 
							830154, 601635, 602849, 702247, 278111, 198394, 324498, 48489, 459258, 280518, 181212, 47301, 759448, 84691, 580806, 857663, 310435, 666559, 155294, 
							970587, 883826, 640595, 552229, 983029, 208691, 214074, 461062, 675520, 350464, 549394, 109138, 933356, 424314, 845600, 775473, 256544, 913011, 762604, 
							881369, 672307, 528942, 985740, 414623, 114378, 694109, 936307, 87004, 414769, 487713, 223521, 427045, 860425, 738551, 454546, 734440, 958490, 255692, 
							88688, 47621, 925987, 155040, 929626, 879259, 203008, 848751, 753394, 305249, 939317, 172931, 668258, 868525, 262847, 842625, 639435, 974373, 303872, 
							930576, 746561, 386094, 792062, 392532, 242273, 13105}, 
				 914077824387L);
		solution(new int[] {6,11,12,12,7,9,2,11,12,4,19,14,16,8,16}, 190);
		
	}
	
	
	
	public static void solution(int[] nums, long answer) {
		System.out.print("Input - ");
		Utilities.printElements(nums);
		long result = maximumTripletValue(nums);
		System.out.println("Result   : " + result);
		System.out.println("Expected : " + answer);
		System.out.println("Assert   : " + (result == answer));
		System.out.println();
    }
	
	
	
	public static long maximumTripletValue(int[] nums) {
		long result = 0, dmax = 0, imax = 0;
		for (int i = 0; i < nums.length; i++) {
			result = Math.max(result, dmax * nums[i]);
			dmax = Math.max(dmax, imax - nums[i]);
			imax = Math.max(imax, nums[i]);
		}
		return result;
	}
	
	
	
    public static long maximumTripletValue_PrefixSum(int[] nums) {
    	int[] prefixMaxSubtraction = new int[nums.length];
    	
    	int maxIValue = 0;
    	for(int index=0; index<nums.length; index++) {
    		if(nums[index]>maxIValue) {
    			maxIValue = nums[index];
    		}
    		prefixMaxSubtraction[index] = maxIValue-nums[index];
    	}

    	int maxJValue = 0;
    	long maxTripletValue = 0;
    	for(int index=nums.length-1; index>=0; index--) {
    		long tripletValue = (long)prefixMaxSubtraction[index]*maxJValue;
    		if(tripletValue > maxTripletValue) {
    			maxTripletValue = tripletValue;
    		}
    		if(nums[index]>maxJValue) {
    			maxJValue = nums[index];
    		}
    	}
    	return maxTripletValue;
    }


}






