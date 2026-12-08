package com.ankurmaurya.greedy.arrangement.maxfrequency;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.ankurmaurya.greedy.utility.Utilities;

/*
 * Task Scheduler
 * 
 * 
 * Type : Medium
 * 
 * 
 * You are given an array of CPU tasks, each labeled with a letter from A to Z, and a number n. 
 * Each CPU interval can be idle or allow the completion of one task. 
 * Tasks can be completed in any order, but there's a constraint: there has to be a gap of at least n intervals between two tasks with the same label.
 * 
 * Return the minimum number of CPU intervals required to complete all tasks.
 * 
 * 
 * 
 * 
   Example 1:
   Input: tasks = ["A","A","A","B","B","B"], n = 2
    Output: 8
    Explanation: A possible sequence is: A -> B -> idle -> A -> B -> idle -> A -> B.
                 After completing task A, you must wait two intervals before doing A again. 
                 The same applies to task B. In the 3rd interval, neither A nor B can be done, so you idle. By the 4th interval, you can do A again as 2 intervals have passed.

   Example 2:
    Input: tasks = ["A","C","A","B","D","B"], n = 1
    Output: 6
    Explanation: A possible sequence is: A -> B -> C -> D -> A -> B.
                 With a cooling interval of 1, you can repeat a task after just one other task.

   Example 3:
	Input: tasks = ["A","A","A", "B","B","B"], n = 3
	Output: 10
	Explanation: A possible sequence is: A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B.
	             There are only two types of tasks, A and B, which need to be separated by 3 intervals. 
	             This leads to idling twice between repetitions of these tasks.

 * 
 * 
 * Constraints:
 *  1 <= tasks.length <= 10power4
 *  tasks[i] is an uppercase English letter.
 *  0 <= n <= 100
 * 
 * 
 * 
 * Solution:
 * 
 * First Submission : 148ms (Beats 5.04%)  48.18MB (Beats 24.52%)
 *  Time Complexity  : O(A+B+C)
 *  Space Complexity : O(A+B)
 *  Used a distribution technique but the runtime was not very good with respect to other submissions of 2ms.
 * 
 *  
 * Learnings: First solution that I thought was the optimized solution where i was laying the task in array structure
 * to visualize the results but it was failing for tasks having the similar frequency due to which I moved to find some 
 * other way of distributing the tasks, finally after a 4 days of effort I found the working solution but it gave runtime
 * of around 150ms which was very poor.
 * 
 * 
 *             
 * 
 * 
 * 
 * 
 * 
 */

public class TaskScheduler {
	

	public static void main(String[] args) {

	    solution(new char[]{'A','C','A','B','D','B'}, 1, 6);
	    solution(new char[]{'A','A','A','A','B','B','B','B','C'}, 3, 14);
		solution(new char[]{'A','A','A','A','B','B','B','B','B','C'}, 3, 17);
		solution(new char[]{'L','L','L','L','L','L','L','L','L','L','L','L'}, 4, 56);
		solution(new char[] { 'A', 'A', 'A', 'A', 'B', 'B', 'C', 'C', 'D', 'D' }, 2, 10);

		solution(new char[] { 'A', 'A', 'A', 'A', 'A', 'A', 'A', 'A', 'A', 'A', 'B', 'B', 'B', 'B', 'B', 'B', 'B', 'B',
				'B', 'B', 'C', 'C', 'C', 'C', 'C', 'C', 'C', 'C', 'C', 'C', 'D', 'D', 'D', 'D', 'D', 'D', 'D', 'D', 'D',
				'D', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'F', 'F', 'F', 'F', 'F', 'F', 'F', 'F', 'F', 'F',
				'G', 'G', 'G', 'G', 'G', 'G', 'G', 'G', 'G', 'G', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'I',
				'I', 'I', 'I', 'I', 'I', 'I', 'I', 'I', 'I', 'J', 'J', 'J', 'J', 'J', 'J', 'J', 'J', 'J', 'J', 'K', 'K',
				'K', 'K', 'K', 'K', 'K', 'K', 'K', 'K', 'L', 'L', 'L', 'L', 'L', 'L', 'L', 'L', 'L', 'L', 'M', 'M', 'M',
				'M', 'M', 'M', 'M', 'M', 'M', 'M', 'N', 'N', 'N', 'N', 'N', 'N', 'N', 'N', 'N', 'N', 'O', 'O', 'O', 'O',
				'O', 'O', 'O', 'O', 'O', 'O', 'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P', 'Q', 'Q', 'Q', 'Q', 'Q',
				'Q', 'Q', 'Q', 'Q', 'Q', 'R', 'R', 'R', 'R', 'R', 'R', 'R', 'R', 'R', 'R', 'S', 'S', 'S', 'S', 'S', 'S',
				'S', 'S', 'S', 'S', 'T', 'T', 'T', 'T', 'T', 'T', 'T', 'T', 'T', 'T', 'U', 'U', 'U', 'U', 'U', 'U', 'U',
				'U', 'U', 'U', 'V', 'V', 'V', 'V', 'V', 'V', 'V', 'V', 'V', 'V', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W',
				'W', 'W', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'Y', 'Y', 'Y', 'Y', 'Y', 'Y', 'Y', 'Y', 'Y',
				'Y', 'Z', 'Z', 'Z', 'Z', 'Z', 'Z', 'Z', 'Z', 'Z', 'Z' }, 8, 260);
		
	}
	
	
	private static void solution(char[] tasks, int n, int answer) {
		System.out.print("Input - ");
		Utilities.printElements(tasks);
		System.out.println("N Intervals - " + n);
		int result = leastInterval(tasks, n);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + (result == answer));
		System.out.println();
	}
	
	
	
	public static int leastInterval(char[] tasks, int n) {
		int[] charFreq = new int[26];
		int len = tasks.length;
		for (int ci = 0; ci < len; ci++) {
			charFreq[tasks[ci] - 'A']++;
		}
		Arrays.sort(charFreq);
		
		int tasksInterval = (charFreq[25]-1)*(n+1)+1;
		for(int i=24; i>=0; i--) {
			if(charFreq[i] == charFreq[i+1]) {
				tasksInterval++;
			} else {
				break;
			}
		}
		return Math.max(len, tasksInterval);
	}
	
	
	public static int leastIntervalFirstSolution(char[] tasks, int n) {
		int len = tasks.length;
		//System.out.println("Length - " + len);

		int[][] charFreq = new int[26][2];
		for (int ci = 0; ci < len; ci++) {
			charFreq[tasks[ci] - 'A'][0]++;
			charFreq[tasks[ci] - 'A'][1] = 1 * tasks[ci];
		}
		Arrays.sort(charFreq, (a, b) -> Integer.compare(b[0], a[0]));
		
		/*
		for (int c = 0; c < charFreq.length; c++) {
			char a = (char) (charFreq[c][1]);
			System.out.println(a + " - " + charFreq[c][0]);
		}
		*/

		//StringBuilder sb = new StringBuilder();
		int intervalCount = 0;
		int taskCounter = 0;
		int intervalGap = n + 1;
		Set<Integer> assignedTasks = new HashSet<>();
		while (taskCounter < len) {
			assignedTasks.clear();
			for (int interval = 0; interval < intervalGap; interval++) {
				int maxFreqCounter = -1;
				int maxFreq = 0;
				int charFreqCounter = 0;
				while(charFreqCounter < 26) {
					if(charFreq[charFreqCounter][0]>maxFreq && !assignedTasks.contains(charFreqCounter)) {
						maxFreq = charFreq[charFreqCounter][0];
						maxFreqCounter = charFreqCounter;
						assignedTasks.add(maxFreqCounter);
					}
					charFreqCounter++;
				}
				if(taskCounter == len) {
					break;
				}

				if(maxFreqCounter!=-1 && charFreq[maxFreqCounter][0]>0) {
					//char a = (char) (charFreq[maxFreqCounter][1]);
					//sb.append(a);
					charFreq[maxFreqCounter][0]--;
					taskCounter++;
					
				}
				//else {
					//sb.append("*");
				//}
				intervalCount++;
			}
			//sb.append("-");
		}
		//System.out.println("--> " + sb.toString());
		
		//return sb.length();
		return intervalCount;
	}
	

}

