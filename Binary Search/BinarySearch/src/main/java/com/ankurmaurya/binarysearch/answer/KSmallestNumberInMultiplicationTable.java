package com.ankurmaurya.binarysearch.answer;


/*
 * Kth Smallest Number in Multiplication Table
 * 
 * Type - Hard
 * 
 * 
 * Nearly everyone has used the Multiplication Table. 
 * The multiplication table of size m x n is an integer matrix mat where mat[i][j] == i * j (1-indexed).
 * 
 * Given three integers m, n, and k, return the kth smallest element in the m x n multiplication table.
 * 
 * 
 * 
 * Example 1:
 *  Input: m = 3, n = 3, k = 5
 *  Output: 3
 *  Explanation: The 5th smallest number is 3.
 * 
 * 
 * Example 2:
 *  Input: m = 2, n = 3, k = 6
 *  Output: 6
 *  Explanation: The 6th smallest number is 6.
 *  
 *  
 *  
 * Constraints:
 * . 1 <= m, n <= 3 * 10power4
 * . 1 <= k <= m * n
 * 
 * 
 * 
 * Solution 
 *  Time Complexity  : O(m*log(m*n)) [9ms     Beats-98.08%] 
 *  Space Complexity : O(1)          [41.57MB Beats-62.20%]
 *  
 *  The problem was Hard but the solution was simple if one knows that Binary Search on Answer can be 
 *  applied here, also it can be solved through Priority Queue but will give TLE error.
 * 
 * 
 */



public class KSmallestNumberInMultiplicationTable {

	public static void main(String[] args) {

		solution(3, 3, 5, 3);
		solution(2, 3, 6, 6);
		solution(5, 5, 7, 4);
		solution(5, 5, 8, 4);
		solution(5, 5, 6, 4);
		solution(5, 5, 5, 3);
		solution(5, 5, 25, 25);
		solution(5, 5, 1, 1);
		solution(5, 5, 19, 12);
		solution(120, 1000, 10000, 2080);
		solution(17452, 29185, 95573422, 23437314);

	}

	
	
	public static void solution(int m, int n, int k, int answer) {
		System.out.println("M - " + m);
		System.out.println("N - " + n);
		System.out.println("K - " + k);
		int result = findKthNumber(m, n, k);
		System.out.println("Result : " + result);
		System.out.println("Answer : " + answer);
		System.out.println("Assert : " + (result == answer));
		System.out.println();
	}
	

	
	public static int findKthNumber(int m, int n, int k) {
		int kthSmallest = 1;
		int low = kthSmallest;
		int high = m * n;
		//int runCount = 0;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			int elementsCount = getSmallerElementsCount(m, n, mid);
			//System.out.println("L : " + low + ", H : " + high + ", M : " + mid + ", KC : " + elementsCount);
			if (elementsCount == k) {
				kthSmallest = mid;
				high = mid - 1;
			} else if (elementsCount > k) {
				kthSmallest = mid;
				high = mid - 1;
			} else {
				low = mid + 1;
			}
			//runCount++;
		}
		//System.out.println("BS Loop Count - " + runCount);
		return kthSmallest;
	}
	
	
	
	public static int getSmallerElementsCount(int m, int n, int number) {
		int elementsCount = 0;
		for (int mc = 1; mc <= m; mc++) {
			if(number < mc) {
				continue;
			}
			
			if(number/mc > n) {
				elementsCount += n;
			} else {
				elementsCount += number/mc;
			}

			/* 
			 * Below code snippet gave Time Limit Exceeded error
			 * 
			while (nc <= n && mc * nc <= number) {
				elementsCount++;
				nc++;
			}
			*/
		}
		return elementsCount;
	}

}





