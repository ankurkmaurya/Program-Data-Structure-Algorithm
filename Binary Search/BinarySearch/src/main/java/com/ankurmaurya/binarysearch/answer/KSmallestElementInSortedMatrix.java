package com.ankurmaurya.binarysearch.answer;


import java.util.PriorityQueue;

import com.ankurmaurya.binarysearch.utility.Utilities;

/*
 * 
 * Kth Smallest Element in a Sorted Matrix
 * 
 * Type : Medium
 * 
 * 
 * Given an n x n matrix where each of the rows and columns is sorted in ascending order, return the kth smallest element in the matrix.
 * 
 * Note that it is the kth smallest element in the sorted order, not the kth distinct element.
 * 
 * You must find a solution with a memory complexity better than O(npower2).
 * 
 * 
 * 
   Example 1:
	Input: matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
	Output: 13
	Explanation: The elements in the matrix are [1,5,9,10,11,12,13,13,15], and the 8th smallest number is 13
	
	
   Example 2:
    Input: matrix = [[-5]], k = 1
	Output: -5
 * 
 * 
 * 
 * Constraints:
 *  . n == matrix.length == matrix[i].length
 *  . 1 <= n <= 300
 *  . -10power9 <= matrix[i][j] <= 10power9
 *  . All the rows and columns of matrix are guaranteed to be sorted in non-decreasing order.
 *  . 1 <= k <= npower2
 * 
 * 
 * 
 * Follow up:
 *  . Could you solve the problem with a constant memory (i.e., O(1) memory complexity)?
 *  . Could you solve the problem in O(n) time complexity? The solution may be too advanced for an interview 
 *    but you may find reading this paper fun.
 * 
 * 
 * Solution:
 * 
 * First Solution : Priority Heap 
 *  Time Complexity  : O(K*logK) [23ms    Beats-24.47%] 
 *  Space Complexity : O(K)      [50.30MB Beats-85.55%] 
 *   Priority Heap is applicable here since the rows and columns of matrix are sorted in ascending order we just 
 *   have to store the row and column along with the number to be sorted and every time we poll to get the smallest 
 *   element and go to that element position and add the elements below and ahead to the queue as those elements 
 *   will be bigger than the element at position which is lowest.
 * 
 * 
 * 
 * Second Solution : Binary Search On Answer
 *  Time Complexity  : O(n*log(max-min) [0ms     Beats-100.00%]
 *  Space Complexity : O(1)             [51.60MB Beats-32.95%]
 *   Binary Search was applicable here as the elements of the columns and rows were sorted we can applied 
 *   Binary Search on Answer technique as the smallest Kth element will be the element between mat[0][0] as lowest 
 *   to mat[n-1][n-1] as highest element and we just have to find the count of number of elements found for the mid
 *   element and adjust the low, high of the answer number accordingly 
 *   
 *   
 */




public class KSmallestElementInSortedMatrix {

	public static void main(String[] args) {
		
		solution(new int[][]{{1, 2}, {3, 3}}, 4, 3);
		solution(new int[][]{{1, 2}, {3, 3}}, 3, 3);
		solution(new int[][]{{1, 2}, {3, 3}}, 2, 2);
		
		solution(new int[][]{{1, 2}, {1, 3}}, 2, 1);
		solution(new int[][]{{1, 2}, {1, 3}}, 1, 1);
		solution(new int[][]{{1, 2}, {1, 3}}, 4, 3);
		
		solution(new int[][]{{1, 5, 11}, {4, 9, 12}, {6, 10, 15}}, 7, 11);
		solution(new int[][]{{1, 5, 11}, {4, 9, 12}, {6, 10, 15}}, 8, 12);
		solution(new int[][]{{1, 5, 11}, {4, 9, 12}, {6, 10, 15}}, 9, 15);
		
		solution(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8, 13);
		solution(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 4, 10);
		solution(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 6, 12);
		solution(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 7, 13);
		solution(new int[][]{{-5}}, 1, -5);
		
		solution(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 3, 1}}, 1, 1);
		solution(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 3, 1}}, 9, 3);
		solution(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 3, 1}}, 8, 1);
		
	}	
	
	
	public static void solution(int[][] matrix, int k, int answer) {
		Utilities.printElements(matrix);
		System.out.println("K - " + k);
		int result = kthSmallestBinarySearch(matrix, k);
		System.out.println("Result : " + result);
		System.out.println("Answer : " + answer);
		System.out.println("Assert : "+ (result == answer));
		System.out.println();
    }
	

	
	//Binary Search
    public static int kthSmallestBinarySearch(int[][] matrix, int k) {
    	//Binary Search On Answer
    	int low = matrix[0][0];                                     // Smallest
    	int high = matrix[matrix[0].length-1][matrix[0].length-1];  // Largest
    	int kSmallest = low;
    	//int runCount = 0;
    	while(low<=high) {
    		int mid = low + (high - low)/2;
    		int position = getLowestElementsCount(matrix, mid);
    		//System.out.println("Low - " + low + ", High - " + high + ", Mid - " + mid+ ", Count - " + position);
    		if(position == k) {
    			kSmallest = mid;
    			high = mid-1;
    		}
    		else if(position > k) {
    			kSmallest = mid;
    			high = mid-1;
    		} 
    		else {
    			low = mid+1;
    		}
    		//runCount ++;
    	}
    	//System.out.println("Runs : " + runCount);
    	return kSmallest;
    }
    
    
    private static int getLowestElementsCount(int[][] matrix, int element) {
    	int positionCount = 0;
    	for(int i=0; i<matrix.length; i++) {
    		int low = 0;
    		int high = matrix.length-1;
    		int index = -1;
    		while(low<=high) {
    			int mid = low + (high-low)/2;
    			if(matrix[i][mid] == element) {
    				index = mid;
    				low = mid+1;
    			}
    			else if(matrix[i][mid] > element) {
    				high = mid-1;
    			}
    			else {
    				index = mid;
    				low = mid+1;
    			}
    		}
    		positionCount += index==-1 ? 0 : index+1;
    	}
    	return positionCount;
    }
    
    
    //Priority Queue
    public static int kthSmallestHeap(int[][] matrix, int k) {
		int len = matrix.length;
		PriorityQueue<int[]> minElementQueue = new PriorityQueue<>((a,b) -> {
			return a[0] - b[0];
		});
		
		minElementQueue.offer(new int[] {matrix[0][0], 0, 0});
		int kElement = minElementQueue.peek()[0];
		
		int kCount = 0;
		while(kCount<k) {
			int[] matData = minElementQueue.poll();
			kElement = matData[0];
			int row = matData[1];
			int col = matData[2];
			
			if(row+1 < len && matrix[row+1][col] != Integer.MAX_VALUE) {
				minElementQueue.offer(new int[] {matrix[row+1][col], row+1, col});
				matrix[row+1][col] = Integer.MAX_VALUE;
			}
			
			if(col+1 < len && matrix[row][col+1] != Integer.MAX_VALUE) {
				minElementQueue.offer(new int[] {matrix[row][col+1], row, col+1});
				matrix[row][col+1] = Integer.MAX_VALUE;
			}
			kCount++;
		}
		return kElement; 
	}
	
	
}




