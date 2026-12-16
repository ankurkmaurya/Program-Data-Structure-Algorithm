package com.ankurmaurya.greedy.positions;

import com.ankurmaurya.greedy.utility.Utilities;

/*
 * Can Place Flowers
 * 
 * 
 * Type : Easy
 * 
 * 
 * You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in adjacent plots.
 * 
 * Given an integer array flowerbed containing 0's and 1's, where 0 means empty and 1 means not empty, and an integer n, 
 * return true if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule and false otherwise.
 * 
 * 
 * Example 1:
	Input: flowerbed = [1,0,0,0,1], n = 1
	Output: true
 * 
 * 
 * Example 2:
	Input: flowerbed = [1,0,0,0,1], n = 2
	Output: false
 * 
 *  
 * Constraints:
 *  . 1 <= flowerbed.length <= 2 * 10power4
 *  . flowerbed[i] is 0 or 1.
 *  . There are no two adjacent flowers in flowerbed.
 *  . 0 <= n <= flowerbed.length
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 * 
 * 
 */


public class CanPlaceFlowers {

	public static void main(String[] args) {
		solution(new int[] {1,0,0,0,1}, 1, true);
		solution(new int[] {1,0,0,0,1}, 2, false);
		solution(new int[] {1,0,0,0,1}, 1, true);
		solution(new int[] {1,0,0,0,1,0,0}, 2, true);
		solution(new int[] {0,0,1,0,0,0,1}, 2, true);
		solution(new int[] {0,0,1,0,0,0,1,0,0}, 3, true);
		solution(new int[] {0,0,0,0,1}, 2, true);
		solution(new int[] {0}, 1, true);
		solution(new int[] {0,0}, 1, true);
		solution(new int[] {0,0,0}, 1, true);
		solution(new int[] {0,0,0}, 2, true);
	}
	
	
	
	private static void solution(int[] flowerbed, int n, boolean answer) {
		System.out.print("Input : ");
		Utilities.printElements(flowerbed);
		boolean result = canPlaceFlowers(flowerbed, n);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + (answer==result));
		System.out.println();
	}
	
	
	
	public static boolean canPlaceFlowers(int[] flowerbed, int n) {
		 int flowers = n;
		 for(int p=0; p<flowerbed.length; p++) {
			 int prevPlot = p==0 ? 0 : flowerbed[p-1];
			 int nextPlot = (p+1)==flowerbed.length ? 0 : flowerbed[p+1];
			 
			 if(prevPlot == 0 && flowerbed[p] == 0 && nextPlot == 0) {
				 flowers--;
				 flowerbed[p] = 1;
			 }
		 }
		 return (flowers<=0);
	}

}


