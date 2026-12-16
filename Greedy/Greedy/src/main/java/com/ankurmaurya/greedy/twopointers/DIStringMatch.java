package com.ankurmaurya.greedy.twopointers;

import java.util.Arrays;

import com.ankurmaurya.greedy.utility.Utilities;

/*
 * 
 * DI String Match
 * 
 * Type : Easy
 * 
 * 
 * A permutation perm of n + 1 integers of all the integers in the range [0, n] 
 * can be represented as a string s of length n where:
 * 
 * 	. s[i] == 'I' if perm[i] < perm[i + 1], and
 * 	. s[i] == 'D' if perm[i] > perm[i + 1].
 * 
 * Given a string s, reconstruct the permutation perm and return it. 
 * If there are multiple valid permutations perm, return any of them.
 * 
 * 
 * Example 1:
	Input: s = "IDID"
	Output: [0,4,1,3,2]
	
   Example 2:
	Input: s = "III"
	Output: [0,1,2,3]
	
   Example 3:
	Input: s = "DDI"
	Output: [3,2,0,1]
 * 
 * 
 * 
 * Constraints:
 *  . 1 <= s.length <= 10power5
 *  . s[i] is either 'I' or 'D'.
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 * 
 * 
 * 
 */


public class DIStringMatch {

	
	public static void main(String[] args) {
		
		solution("IDID", new int[] {0,4,1,3,2});
		solution("III", new int[] {0,1,2,3});
		solution("DDI", new int[] {3,2,0,1});
		solution("IIIIDIDDI", new int[] {0,1,2,3,9,4,8,7,5,6});
    
	}
	
	
	private static void solution(String s, int[] answer) {
		System.out.println("Input : " + s);
		int[] result = diStringMatch(s);
		System.out.print("Result   - ");
		Utilities.printElements(result);
		System.out.print("Expected - ");
		Utilities.printElements(answer);
		System.out.println("Assert - " + Arrays.equals(result, answer));
		System.out.println();
	}
	
	
	public static int[] diStringMatch(String s) {
		int[] perm = new int[s.length()+1];
	    int low = 0;
	    int high = s.length();
	    int permIndex = 0;
	    for(char c : s.toCharArray()) {
	    	if(c == 'I') {
	    		perm[permIndex] = Math.min(low, high);
	    		low++;
	    	}
	    	else if(c == 'D') {
	    		perm[permIndex] = Math.max(low, high);
	    		high--;
	    	}
	    	permIndex++;
	    }
	    perm[permIndex] = low;
		return perm;
	}
	
}


