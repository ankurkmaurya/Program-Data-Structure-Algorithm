package com.ankurmaurya.hashtable.arrangement;

import java.util.HashMap;
import java.util.Map;

import com.ankurmaurya.hashtable.utility.Utilities;

/*
 * Task Scheduler II
 * 
 * Type - Medium
 * 
 * 
 * You are given a 0-indexed array of positive integers tasks, representing tasks that need to be completed in order, where tasks[i] represents the type of the ith task.
 * You are also given a positive integer space, which represents the minimum number of days that must pass after the completion of a task before another task of the same type can be performed.
 * 
 * Each day, until all tasks have been completed, you must either:
 *  - Complete the next task from tasks, or
 *  - Take a break.
 *  
 * Return the minimum number of days needed to complete all tasks.
 * 
 * 
 * Example 1:
	Input: tasks = [1,2,1,2,3,1], space = 3
	Output: 9
	Explanation:
		One way to complete all tasks in 9 days is as follows:
		Day 1: Complete the 0th task.
		Day 2: Complete the 1st task.
		Day 3: Take a break.
		Day 4: Take a break.
		Day 5: Complete the 2nd task.
		Day 6: Complete the 3rd task.
		Day 7: Take a break.
		Day 8: Complete the 4th task.
		Day 9: Complete the 5th task.
		It can be shown that the tasks cannot be completed in less than 9 days.

 * Example 2:
	Input: tasks = [5,8,8,5], space = 2
	Output: 6
	Explanation:
		One way to complete all tasks in 6 days is as follows:
		Day 1: Complete the 0th task.
		Day 2: Complete the 1st task.
		Day 3: Take a break.
		Day 4: Take a break.
		Day 5: Complete the 2nd task.
		Day 6: Complete the 3rd task.
		It can be shown that the tasks cannot be completed in less than 6 days.
 * 
 * 
 * 
 * Constraints:
 *  1 <= tasks.length <= 10power5
 *  1 <= tasks[i] <= 10power9
 *  1 <= space <= tasks.length
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(N)
 *  Space Complexity : O(N)
 * 
 * 
 */

public class TaskSchedulerII {

	public static void main(String[] args) {
		
		solution(new int[] { 1, 2, 1, 2, 3, 1 }, 3, 9);
		solution(new int[] { 5, 8, 8, 5 }, 2, 6);
		solution(new int[] { 1, 2, 1, 2, 3, 1 }, 6, 15);

	}

	private static void solution(int[] tasks, int space, long answer) {
		System.out.print("Input - ");
		Utilities.printElements(tasks);
		System.out.println("Space - " + space);
		long result = taskSchedulerII(tasks, space);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + (result == answer));
		System.out.println();
	}

	
	public static long taskSchedulerII(int[] tasks, int space) {
		long daysCount = 0;
		Map<Integer, Long> taskEligibilityMap = new HashMap<>();
		for (int task : tasks) {
			Long eligibleDay = taskEligibilityMap.get(task);
			if (eligibleDay != null) {
				daysCount = Math.max(daysCount, (eligibleDay + space + 1));
			}

			taskEligibilityMap.put(task, daysCount);
			daysCount++;
		}
		return daysCount;
	}
	

	public long taskSchedulerII_Simple(int[] tasks, int space) {
		long daysCount = 1;

		Map<Integer, Long> taskEligibilityMap = new HashMap<>();
		int taskIndex = 0;
		while (taskIndex < tasks.length) {
			int task = tasks[taskIndex];

			Long eligibleDay = 0L;
			if (taskEligibilityMap.containsKey(task)) {
				eligibleDay = taskEligibilityMap.get(task);
			}

			if (daysCount > eligibleDay || eligibleDay == 0) {
				taskEligibilityMap.put(task, (daysCount + space));
				taskIndex++;
			} else {
				daysCount = eligibleDay;
			}
			daysCount++;
		}
		return daysCount - 1;
	}

}





