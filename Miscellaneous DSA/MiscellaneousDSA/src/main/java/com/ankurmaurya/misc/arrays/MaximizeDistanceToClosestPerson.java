package com.ankurmaurya.misc.arrays;

import com.ankurmaurya.misc.utility.Utilities;


/*
 * Maximize Distance to Closest Person
 * 
 * Type : Medium
 * 
 * You are given an array representing a row of seats where seats[i] = 1 represents a person sitting in the ith seat, 
 * and seats[i] = 0 represents that the ith seat is empty (0-indexed).
 * There is at least one empty seat, and at least one person sitting.
 * Alex wants to sit in the seat such that the distance between him and the closest person to him is maximized. 
 * 
 * Return that maximum distance to the closest person.
 * 
 * 
 * Example 1:
	Input: seats = [1,0,0,0,1,0,1]
	Output: 2
	Explanation: 
		If Alex sits in the second open seat (i.e. seats[2]), then the closest person has distance 2.
		If Alex sits in any other open seat, the closest person has distance 1.
		Thus, the maximum distance to the closest person is 2.

   Example 2:
	Input: seats = [1,0,0,0]
	Output: 3
	Explanation: 
		If Alex sits in the last seat (i.e. seats[3]), the closest person is 3 seats away.
		This is the maximum distance possible, so the answer is 3.
	
   Example 3:
	Input: seats = [0,1]
	Output: 1
 * 
 * 
 * 
 * Constraints:
 *  2 <= seats.length <= 2 * 10power4
 *  seats[i] is 0 or 1.
 *  At least one seat is empty.
 *  At least one seat is occupied.
 * 
 * 
 * Solution:
 * Array [3ms Beats-58.88%, 47.08MB Beats-79.97%]
 *  Time Complexity  : O(N)
 *  Space Complexity : O(1)
 * 
 * 
 */

public class MaximizeDistanceToClosestPerson {

	public static void main(String[] args) {
		
		solution(new int[] {0,0,0,0,0,0,1}, 6);
		solution(new int[] {1,0,1,1,0,0,0,0,0,1,0,0,0,1}, 3);
		solution(new int[] {1,0,0,1,0,0,0,1,1,1,0,0,0,0,0,0,1,0,0,0,0,0}, 5);
		solution(new int[] {0,0,0,0,0,0,1,0,0,1,0,0,0,1,1,1,0,0,0,0,0,0,1,0,0,0,0,0}, 6);
		solution(new int[] {0,1,1,1,0,0,1,0,0}, 2);
		solution(new int[] {0,0,0,0,1,1,1,0,0,1,0,0}, 4);
		solution(new int[] {1,0,1}, 1);
		solution(new int[] {0,1,0}, 1);
		solution(new int[] {1,0,0,0,1,0,1}, 2);
		solution(new int[] {1,0,0,0}, 3);
		solution(new int[] {0,0,0,0,0,0,1}, 6);
		solution(new int[] {0,1}, 1);
		solution(new int[] {1,0,0,0,0,1,0,1}, 2);
		solution(new int[] {1,0,0,0,0,0,0,1,0,1}, 3);
		solution(new int[] {0,1,0,1,0,1,0,0,0,1,0,0,1,0}, 2);
		
	}
	
	
	
	public static void solution(int[] nums, int answer) {
		System.out.print("Input : ");
		Utilities.printElements(nums);
		int result = maxDistToClosest(nums);
		System.out.println("Result   : " + result);
		System.out.println("Expected : " + answer);
		System.out.println("Assert : " + (result == answer));
		System.out.println();
    }
	
	
	
	//Solution Time Complexity : 3ms 
	public static int maxDistToClosest(int[] seats) {
		int dist = 0;
		int left = -1;
		for(int right=0; right < seats.length; right++) {
			if(seats[right] == 1) {
				if(left == -1) {
					dist = Math.max(dist, right);
				}
				else {
					dist = Math.max(dist, (right-left) / 2);
				}
				left = right;
			}
		}
		return Math.max(dist, seats.length-1-left);
	}
	
	
	
	//Solution Time Complexity : 6ms 
	public static int maxDistToClosest1(int[] seats) {
		int[] longestEmptySeatsBlock = null;
		
		int[] currentEmptySeatsBlock = new int[] {-1, -1, 0};
		for(int index=0; index<seats.length; index++) {
			int seat = seats[index];
			
			if(seat == 0) {
				currentEmptySeatsBlock[2]++;
			}
			else {
				if(currentEmptySeatsBlock[0] == -1 && currentEmptySeatsBlock[2] == 0) {
					currentEmptySeatsBlock[0] = index;
				} 
				else {
					currentEmptySeatsBlock[1] = index;
				}
				
				if(longestEmptySeatsBlock == null || getDistance(currentEmptySeatsBlock)>getDistance(longestEmptySeatsBlock)) {
					longestEmptySeatsBlock = currentEmptySeatsBlock;
				} 
				//System.out.print(":- ");
				//Utilities.printElements(currentEmptySeatsBlock);
				currentEmptySeatsBlock = new int[] {index, -1, 0};
			}
		}
		if(longestEmptySeatsBlock == null || getDistance(currentEmptySeatsBlock)>getDistance(longestEmptySeatsBlock)) {
			longestEmptySeatsBlock = currentEmptySeatsBlock;
		} 
		//System.out.print("Miss:- ");
		//Utilities.printElements(longestEmptySeatsBlock);

		return getDistance(longestEmptySeatsBlock);
	}
	
	
	private static int getDistance(int[] emptySeatsBlock) {
		int longestSeatDistance = 0;
		if(emptySeatsBlock[0] == -1 || emptySeatsBlock[1] == -1) {
			longestSeatDistance = emptySeatsBlock[2];
		}
		else {
			if(emptySeatsBlock[2] == 1) {
				longestSeatDistance = emptySeatsBlock[2];
			}
			else if(emptySeatsBlock[2]%2 == 0) {
				longestSeatDistance = emptySeatsBlock[2]/2;
			}
			else if(emptySeatsBlock[2]%2 == 1) {
				longestSeatDistance = (emptySeatsBlock[2]/2) + 1;
			}
		}
		return longestSeatDistance;
	}
	

}

