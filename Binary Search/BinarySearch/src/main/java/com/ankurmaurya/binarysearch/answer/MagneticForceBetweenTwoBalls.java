package com.ankurmaurya.binarysearch.answer;

import java.util.Arrays;

import com.ankurmaurya.binarysearch.utility.Utilities;

/*
 * Magnetic Force Between Two Balls
 * 
 * Type : Medium
 * 
 * 
 * In the universe Earth C-137, Rick discovered a special form of magnetic force between two balls if they are put in his new invented basket. 
 * Rick has n empty baskets, the ith basket is at position[i], Morty has m balls and needs to distribute the balls into the baskets such that 
 * the minimum magnetic force between any two balls is maximum.
 * 
 * Rick stated that magnetic force between two different balls at positions x and y is |x - y|.
 * 
 * Given the integer array position and the integer m. Return the required force.
 * 
 * 
 * Example 1:
	Input: position = [1,2,3,4,7], m = 3
	Output: 3
	Explanation: Distributing the 3 balls into baskets 1, 4 and 7 will make the magnetic force between ball pairs [3, 3, 6]. 
	The minimum magnetic force is 3. We cannot achieve a larger minimum magnetic force than 3.
 * 
 * Example 2:
	Input: position = [5,4,3,2,1,1000000000], m = 2
	Output: 999999999
	Explanation: We can use baskets 1 and 1000000000.
	
 * 
 * 
 * Constraints:
 * 	n == position.length
 *  2 <= n <= 10power5
 *  1 <= position[i] <= 10power9
 *  All integers in position are distinct.
 *  2 <= m <= position.length
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(logN)
 *  Space Complexity : O(1)
 * 
 * 	Binary Search on Answer technique can be applied here only the tricky part was finding the count of balls 
 * 	that can be placed between the two positions for all the given positions where the Answer(Force) to be evaluated 
 * 	will be equal to or less than the difference between the two positions.
 * 
 * 
 */


public class MagneticForceBetweenTwoBalls {

	
	public static void main(String[] args) {

		solution(new int[] {1,2,3,4,7}, 3, 3);
		solution(new int[] {5,4,3,2,1,1000000000}, 2, 999999999);
		solution(new int[] {1,2,3,4,5,6,7,8,9,10}, 4, 3);
		
	}
	
	
	
	public static void solution(int[] nums, int k, int answer) {
		System.out.print("Input - ");
		Utilities.printElements(nums);
		System.out.println("K - " + k);
		int result = maxDistance(nums, k);
		System.out.println("Result   : " + result);
		System.out.println("Expected : " + answer);
		System.out.println("Assert   : "+ (result == answer));
		System.out.println();
    }
	
	
	
	public static int maxDistance(int[] position, int m) {
		Arrays.sort(position);
		
		int lowestForce = 0;
		int highestForce = position[position.length-1] - position[0];
		int maxForce = 0;
		while(lowestForce <= highestForce) {
			int possibleForce = lowestForce + (highestForce - lowestForce)/2;
			
			int ballsCount = canBePlacedBallsCount(position, m, possibleForce);
			System.out.println("Low - " + lowestForce +", High - " + highestForce +", Mid - " + possibleForce +", Ball Count - " + ballsCount);
			
			if(ballsCount >= m) {
				maxForce = possibleForce;
				lowestForce = possibleForce+1;
			}
			else {
				highestForce = possibleForce-1;
			}
		}
		return maxForce;
	}
	
	
	
	public static int canBePlacedBallsCount(int[] position, int m, int possibleForce) {
		/*
		 * Here we are counting how many balls can be placed in the given positions 
		 * having the absolute position difference satisfying the possible Force
		 */
		int ballsCount = 0;
		int currenttPosition = 0;
		int nextPosition = currenttPosition+1;
		while(nextPosition<position.length) {
			if((position[nextPosition] - position[currenttPosition]) >= possibleForce) {
				//Absolute Position Difference is greater than equal to the possible Force
				ballsCount++;
				currenttPosition = nextPosition;
			}
			nextPosition++;
		}
		return ballsCount+1;
	}

}



