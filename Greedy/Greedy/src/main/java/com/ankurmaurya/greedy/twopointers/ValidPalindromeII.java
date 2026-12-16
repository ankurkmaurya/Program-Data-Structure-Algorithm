package com.ankurmaurya.greedy.twopointers;

/*
 * 
 * Valid Palindrome II
 * 
 * Type : Easy
 * 
 * 
 * Given a string s, return true if the s can be palindrome after deleting at most one character from it.
 * 
 * 
 * Example 1:
	Input: s = "aba"
	Output: true
 * 
 * 
 * Example 2:
    Input: s = "abca"
	Output: true
	Explanation: You could delete the character 'c'.
 * 
 * 
 * Example 3:
	Input: s = "abc"
	Output: false
 * 
 * 
 * Constraints:
 * 	1 <= s.length <= 105
 * 	s consists of lowercase English letters.
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 * 
 * 
 */


public class ValidPalindromeII {

	public static void main(String[] args) {
		solution("ebcbbececabbacecbbcbe", true);
		solution("ecexuec", false);
		solution("ecexec", true);
		solution("cuucu", true);
		solution("eceec", true);
		solution("eeeeeeexe", true);
		solution("eeeceeexe", false);
		solution("zryxeededexyz", false);
		solution("aba", true);
		solution("madam", true);
		solution("maddam", true);
		solution("maduam", true);
		solution("maduuam", true);
		solution("madvuam", false);
		solution("adam", true);
		solution("abca", true);
		solution("acba", true);
		solution("abc", false);
		solution("abbca", true);
		solution("abbcda", false);
		solution("acbba", true);
		solution("abbcda", false);
	}
	
	
	private static void solution(String s, boolean answer) {
		System.out.println("Input : " + s);
		boolean result = validPalindrome(s);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + (answer==result));
		System.out.println();
	}
	
	
    public static boolean validPalindrome(String s) {
    	if(isPalindrome(s)) {
    		return true;
    	}
    	
    	int startP = 0;
    	int endP = s.length()-1;
    	while(startP<endP) {
    		if(s.charAt(startP) == s.charAt(endP)) {
    			startP++;
    			endP--;
    		}
    		else {
    			boolean skipStartCharIsPalindrome = isPalindrome(s.substring(startP+1, endP+1));
    			boolean skipEndCharIsPalindrome = isPalindrome(s.substring(startP, endP));
    			return (skipStartCharIsPalindrome || skipEndCharIsPalindrome);
    		}
    	}
    	return true;
    }
    
    
    private static boolean isPalindrome(String s) {
    	int startP = 0;
    	int endP = s.length()-1;
    	while(startP<endP) {
    		if(s.charAt(startP) == s.charAt(endP)) {
    			startP++;
    			endP--;
    		}
    		else {
    			return false;
    		}
    	}
    	return true;
    }

}


