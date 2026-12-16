package com.ankurmaurya.greedy.frequency;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


/*
 * Longest Palindrome
 * 
 * Type : Easy
 * 
 * 
 * Given a string s which consists of lowercase or uppercase letters, return the length of the longest 
 * palindrome that can be built with those letters.
 * 
 * Letters are case sensitive, for example, "Aa" is not considered a palindrome.
 * 
 * 
 * Example 1:
	Input: s = "abccccdd"
	Output: 7
	Explanation: One longest palindrome that can be built is "dccaccd", whose length is 7.

 * Example 2:
	Input: s = "a"
	Output: 1
	Explanation: The longest palindrome that can be built is "a", whose length is 1. 
 * 
 * 
 * 
 * Constraints:
 *  . 1 <= s.length <= 2000
 *  . s consists of lowercase and/or uppercase English letters only.
 * 
 * 
 * Solution:
 *  Time Complexity  : O(n)
 *  Space Complexity : O(1)
 *  
 * 
 * 
 */


public class LongestPalindrome {

	public static void main(String[] args) {
		
		solution("ababababa", 9);
		solution("ccc", 3);
		solution("looooooongestpalindrOme", 13);
		solution("abcdeedcba", 10);
		solution("bbbabab", 7);
		solution("abccccdd", 7);
		solution("a", 1);
		solution("aAbBABba", 8);
		solution("abcdefghijklmnoPQrstuvwxyz", 1);
		solution("abcdeedcbaxyz", 11);
		solution("abbbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab" + 
		         "babbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab" + 
				 "babbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab" + 
		         "babbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabb" +
				 "abbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab" +
		         "babbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab" +
				 "babbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbab", 1122);
		
		solution("civilwartestingwhetherthatnaptionoranynartionsoconceivedandsodedicatedcanlongendureWeareqmetonagreatbattlefiemldoftzhatwarWehavecometodedicpateaportionofthatfieldasafinalrestingplace"+
		         "forthosewhoheregavetheirlivesthatthatnationmightliveItisaltogetherfangandproperthatweshoulddothisButinalargersensewecannotdedicatewecannotconsecratewecannothallowthisgroundThebravelmen"+
				"livinganddeadwhostruggledherehaveconsecrateditfaraboveourpoorponwertoaddordetractTgheworldadswfilllittlenotlenorlongrememberwhatwesayherebutitcanneverforgetwhattheydidhereItisforustheliv"+
		         "ingrathertobededicatedheretotheulnfinishedworkwhichtheywhofoughtherehavethusfarsonoblyadvancedItisratherforustobeherededicatedtothegreattdafskremainingbeforeusthatfromthesehonoreddeadwet"+
				"akeincreaseddevotiontothatcauseforwhichtheygavethelastpfullmeasureofdevotionthatweherehighlyresolvethatthesedeadshallnothavediedinvainthatthisnationunsderGodshallhaveanewbirthoffreedomand"+
		         "thatgovernmentofthepeoplebythepeopleforthepeopleshallnotperishfromtheearth", 983);
		
	}
	
	
	private static void solution(String s, int answer) {
		System.out.println("Input : " + s);
		int result = longestPalindrome(s);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + (answer==result));
		System.out.println();
	}
	
	
	public static int longestPalindrome(String s) {
		int[] charFreq = new int[128];
		for(int index=0; index<s.length(); index++) {
			charFreq[s.charAt(index)]++;
		}

		int lPCount = 0;
		boolean oneLeft = false;
		for(int i=0; i<charFreq.length; i++) {
			if(charFreq[i]==0) {
				continue;
			}

			if(charFreq[i]%2==0) {
				lPCount += charFreq[i];
			}
			else {
				lPCount += charFreq[i]-1;
				oneLeft = true;
			}
		}
		if(oneLeft) {
			lPCount++;
		}
		
        return lPCount;
    }
	
	
	public static int longestPalindrome_HashMap(String s) {
		Map<Character, Integer> charFrequencyMap = new HashMap<>();
		for(char c : s.toCharArray()) {
			if(charFrequencyMap.containsKey(c)) {
				Integer count = charFrequencyMap.get(c);
				charFrequencyMap.put(c, ++count);
			} else {
				charFrequencyMap.put(c, 1);
			}
		}
		
		int cFI = 0;
		int[][] charFrequency = new int[charFrequencyMap.size()][2];
		for(Map.Entry<Character, Integer> charFrequencyentry : charFrequencyMap.entrySet()) {
			charFrequency[cFI][0] = charFrequencyentry.getKey();
			charFrequency[cFI][1] = charFrequencyentry.getValue();
			cFI++;
		}
		
		if(charFrequencyMap.size() == 1) {
			return charFrequency[0][1];
		}
		
		Arrays.sort(charFrequency, (a,b)-> {
			return Integer.compare(b[1], a[1]);
		});
	
		
		int lPCount = 0;
		boolean oneLeft = false;
		for(int i=0; i<charFrequency.length; i++) {
			System.out.println((char)charFrequency[i][0] +" -> " + charFrequency[i][1]);
			if( charFrequency[i][1] == 1) {
				oneLeft = true;
				break;
			}
			
			if(charFrequency[i][1]%2==0) {
				lPCount += charFrequency[i][1];
				charFrequency[i][1] = 0;
			}
			else {
				lPCount += charFrequency[i][1]-1;
				charFrequency[i][1] = 1;
				oneLeft = true;
			}
		}
		
		if(oneLeft) {
			return lPCount+1;
		}
        return lPCount;
    }

}


