package com.ankurmaurya.binarysearch.answer;

import java.util.Arrays;

import com.ankurmaurya.binarysearch.utility.Utilities;

/*
 * Maximum Tastiness of Candy Basket
 * 
 * Type : Medium
 * 
 * 
 * You are given an array of positive integers price where price[i] denotes the price of the ith candy and a positive integer k.
 * The store sells baskets of k distinct candies. The tastiness of a candy basket is the smallest absolute difference of the prices of any two candies in the basket.
 * Return the maximum tastiness of a candy basket.
 * 
 * 
 * Example 1:
	Input: price = [13,5,1,8,21,2], k = 3
	Output: 8
	Explanation: Choose the candies with the prices [13,5,21].
	The tastiness of the candy basket is: min(|13 - 5|, |13 - 21|, |5 - 21|) = min(8, 8, 16) = 8.
	It can be proven that 8 is the maximum tastiness that can be achieved.
	
 * Example 2:
	Input: price = [1,3,1], k = 2
	Output: 2
	Explanation: Choose the candies with the prices [1,3].
	The tastiness of the candy basket is: min(|1 - 3|) = min(2) = 2.
	It can be proven that 2 is the maximum tastiness that can be achieved.

 * Example 3:
	Input: price = [7,7,7,7], k = 2
	Output: 0
	Explanation: Choosing any two distinct candies from the candies we have will result in a tastiness of 0.
 * 
 * 
 * 
 * Constraints:
 *  2 <= k <= price.length <= 10power5
 *  1 <= price[i] <= 10power9
 * 
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n*logn + n*logm)
 *  Space Complexity : O(1)
 *  
 *  Binary Search on Answer technique can be applied here only the tricky part was finding the count of candies 
 *  where there absolute price differences is greater than equal to the Answer(Possible Minimum Price) searched.
 * 
 * 
 */


public class MaximumTastinessOfCandyBasket {
	
	
	public static void main(String[] args) {
		
		solution(new int[] {106,195,138,127,79,119,46,198,166,10,41,151,68,198,126,46,140,35,127}, 12, 8);
		solution(new int[] {34,116,83,15,150,56,69,42,26}, 6, 19);
		solution(new int[] {13,5,1,8,21,2}, 3, 8);
		solution(new int[] {1,3,1}, 2, 2);
		solution(new int[] {7,7,7,7}, 2, 0);
		
	}
	
	
	public static void solution(int[] nums, int k, int answer) {
		Utilities.printElements(nums);
		System.out.println("K - " + k);
		int result = maximumTastiness(nums, k);
		System.out.println("Result   : " + result);
		System.out.println("Expected : " + answer);
		System.out.println("Assert   : "+ (result == answer));
		System.out.println();
    }
	
	
	public static int maximumTastiness(int[] price, int k) {
		Arrays.sort(price);
		Utilities.printElements(price);

		int minPriceDiff = 0;
		int maxPriceDiff = price[price.length - 1] - price[0];

		int maxTastiness = 0;
		int runCount = 0;
		while (minPriceDiff <= maxPriceDiff) {
			int midPriceDiff = minPriceDiff + (maxPriceDiff - minPriceDiff) / 2;

			int candiesCount = countCandiesGivingTastiness(price, k, midPriceDiff);
			System.out.println("L - " + minPriceDiff + ", H - " + maxPriceDiff + ", M - " + midPriceDiff + ", C - " + candiesCount);
			System.out.println();
			if (candiesCount >= k) {
				maxTastiness = midPriceDiff;
				minPriceDiff = midPriceDiff + 1;
			} else {
				maxPriceDiff = midPriceDiff - 1;
			}
			runCount++;
		}
		System.out.println("Run Count - " + runCount);
		return maxTastiness;
	}
	
	
	public static int countCandiesGivingTastiness(int[] price, int k, int priceDiff) {
		int candiesCount = 0;
		
		System.out.println("Price Diff. - " + priceDiff);
		/*
		 * Two pointers to keep track of the candies in the basket whose
		 * absolute difference is being calculated.
		 * 
		 */
		int fci = 0;
		int scj = fci + 1;
		
		while (scj < price.length) {
			int diff = Math.abs(price[scj] - price[fci]);
			if (diff >= priceDiff) {
				System.out.println("I - " + price[fci] + ", J - " + price[scj] + ", D - " + diff);
				candiesCount++;
				fci = scj;
			}
			scj++;
		}
		return candiesCount + 1;
	}
	
}



