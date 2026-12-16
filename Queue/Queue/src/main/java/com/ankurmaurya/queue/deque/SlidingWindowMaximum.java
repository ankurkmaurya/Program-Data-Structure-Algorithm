package com.ankurmaurya.queue.deque;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.PriorityQueue;

import com.ankurmaurya.queue.utility.Utilities;



/*
 * Sliding Window Maximum
 * 
 * Type : Hard
 * 
 * 
 * You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. 
 * You can only see the k numbers in the window. Each time the sliding window moves right by one position.
 * 
 * Return the max sliding window.
 * 
 * 
 * Example 1:
	Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
	Output: [3,3,5,5,6,7]
	Explanation: 
	Window position                Max
	---------------               -----
	[1  3  -1] -3  5  3  6  7       3
	 1 [3  -1  -3] 5  3  6  7       3
	 1  3 [-1  -3  5] 3  6  7       5
	 1  3  -1 [-3  5  3] 6  7       5
	 1  3  -1  -3 [5  3  6] 7       6
	 1  3  -1  -3  5 [3  6  7]      7
 * 
 * 
 * Example 2:
	Input: nums = [1], k = 1
	Output: [1]
 * 
 * 
 * Constraints:
 *  1 <= nums.length <= 10power5
 *  -10power4 <= nums[i] <= 10power4
 *  1 <= k <= nums.length
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(k) //Queue size of k window
 * 
 */

public class SlidingWindowMaximum {

	
	public static void main(String[] args) {
		
		solution(new int[] {1,3,-1,-3,5,3,6,7}, 3, new int[] {3,3,5,5,6,7});
		solution(new int[] {1,3,-1,2,0,3,6,7}, 3, new int[] {3,3,2,3,6,7});
		solution(new int[] {1}, 1, new int[] {1});
		
	}
	
	
	public static void solution(int[] nums, int k, int[] answer) {
		System.out.print("Input - ");
		Utilities.printElements(nums);
		System.out.println("K - " + k);
		int[] result = maxSlidingWindow(nums, k);
		System.out.print("Result : ");
		Utilities.printElements(result);
		System.out.print("Expected : ");
		Utilities.printElements(answer);
		System.out.println("Assert : " + Arrays.equals(result, answer));
		System.out.println();
    }
	
	
	/*
	 * Dequeue
	 * Runtime :  33ms      Beats : 32.36%
	 * Memory  :  142.92MB  Beats : 78.82%
	 * 
	 */
	public static int[] maxSlidingWindow(int[] nums, int k) {
		Deque<Integer> maxDeque = new ArrayDeque<>();
		
		int resLen = nums.length - (k-1);
        int[] result = new int[resLen];
        
		int lowerIndex = 0;
		for(int numIndex=0; numIndex<nums.length; numIndex++) {
			if(!maxDeque.isEmpty() && maxDeque.peekFirst()<=(numIndex-k)) {
				maxDeque.pollFirst();
			}
			
			while(!maxDeque.isEmpty() && nums[maxDeque.peekLast()]<=nums[numIndex]) {
				maxDeque.pollLast();
			}
			maxDeque.offerLast(numIndex);
			
			if(numIndex >= k-1) {
				result[lowerIndex] = nums[maxDeque.peekFirst()];
				lowerIndex++;
			}
		}
		return result;
	}
	
	
	
	/* 
	 * 
	 * Priority Queue
	 * 
	 * Runtime : 78ms       Beats : 10.93%
	 * Memory  : 157.86 MB  Beats : 6.85%
	 * 
	 */
	public static int[] maxSlidingWindow_PriorityQueue(int[] nums, int k) {
    	int resLen = nums.length - (k-1);
        int[] result = new int[resLen];
        
        PriorityQueue<int[]> maxQueue = new PriorityQueue<>((a,b)-> {
        	return Integer.compare(b[0],a[0]);
        });

        int lowerIndex = 0;
        for(int numIndex=0; numIndex<nums.length; numIndex++) {
        	maxQueue.offer(new int[] {nums[numIndex], numIndex});
        	if(maxQueue.size() >= k) {
        		while(maxQueue.peek()[1]<lowerIndex) {
        			maxQueue.poll();
        		}
        		
        		int[] a = maxQueue.peek();
        		result[lowerIndex] = a[0];
        		lowerIndex++;
        	}
        }
        return result;
    }

	
	
	/*
	 * 
	 * Priority Queue
	 * 
	 * Error : Time Limit Exceeded (TLE)
	 * 
	 */
    public static int[] maxSlidingWindow_PriorityQueue_TLE(int[] nums, int k) {
    	int resLen = nums.length - (k-1);
        int[] result = new int[resLen];
        
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>((a,b)-> {
        	return Integer.compare(b,a);
        });

        int lowerIndex = 0;
        for(int numIndex=0; numIndex<nums.length; numIndex++) {
        	maxQueue.offer(nums[numIndex]);
        	if(maxQueue.size() == k) {
        		result[lowerIndex] = maxQueue.peek();
        		maxQueue.remove(nums[lowerIndex]);
        		lowerIndex++;
        	}
        }
        return result;
    }

}




