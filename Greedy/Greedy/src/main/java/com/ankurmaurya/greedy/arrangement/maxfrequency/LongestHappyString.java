package com.ankurmaurya.greedy.arrangement.maxfrequency;

import java.util.Arrays;

/*
 * Longest Happy String
 * 
 * Type : Medium
 * 
 * 
 * A string s is called happy if it satisfies the following conditions:
 *  . s only contains the letters 'a', 'b', and 'c'.
 *  . s does not contain any of "aaa", "bbb", or "ccc" as a substring.
 *  . s contains at most a occurrences of the letter 'a'.
 *  . s contains at most b occurrences of the letter 'b'.
 *  . s contains at most c occurrences of the letter 'c'.
 *  
 *  
 *  Given three integers a, b, and c, return the longest possible happy string. 
 *  If there are multiple longest happy strings, return any of them. 
 *  If there is no such string, return the empty string "".
 *  
 *  A substring is a contiguous sequence of characters within a string.
 * 
 * 
 * 
 * 
   Example 1:

	Input: a = 1, b = 1, c = 7
	Output: "ccaccbcc"
	Explanation: "ccbccacc" would also be a correct answer.
	
	
   Example 2:
	
	Input: a = 7, b = 1, c = 0
	Output: "aabaa"
	Explanation: It is the only correct answer in this case.
 * 
 * 
 * 
 * 
 * Constraints:
 *   0 <= a, b, c <= 100
 *   a + b + c > 0
 * 
 * 
 * Solution:
 * 
 * First Submission : 8ms (Beats 5.56%)  48.39MB (Beats 6.38%)
 *  Time Complexity  : O(A+B+C)
 *  Space Complexity : O(A+B+C)
 *  Used a distribution technique but the runtime was not very good with respect to other submissions of 2ms.
 *  
 * 
 * 
 */




public class LongestHappyString {

	public static void main(String[] args) {

		solution(1, 1, 7, "ccaccbcc");
		solution(7, 1, 0, "aabaa");
		solution(7, 3, 0, "aabaabaaba");
		solution(1, 2, 7, "ccbccbccac");
		solution(3, 2, 2, "aabcabc");
		solution(7, 5, 0, "aabbaabaabab");
		solution(0, 0, 7, "cc");
		solution(1, 1, 1, "abc");
		solution(0, 1, 0, "b");
		solution(1, 1, 0, "ab");
		solution(2, 2, 0, "abab");
		solution(1, 2, 0, "bab");
		solution(3, 3, 9, "ccaccaccaccbbcb");
		solution(31, 62, 15, "bbacbbacbbacbbacbbacbbacbbacbbacbbacbbacbbacbbacbbacbbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbabbababcc");

	}
	
	
	private static void solution(int a, int b, int c, String answer) {
		System.out.println("Input : a - " + a + ", b - " + b + ", c - " + c);
		String result = longestDiverseString(a, b, c);
		System.out.println("Result   - " + result);
		System.out.println("Expected - " + answer);
		System.out.println("Assert   - " + result.equals(answer));
		System.out.println();
	}

	
	
	//Optimal Solution of 2ms
	public static String longestDiverseStringMostOptimized(int a, int b, int c) {
        int[] count = { a, b, c };
        char[] chars = { 'a', 'b', 'c' };

        StringBuilder sb = new StringBuilder();
        while (true) {
            int best = -1;
            int len = sb.length();

            for (int i = 0; i < 3; i++) {
                if (count[i] == 0)
                    continue;

                if (len >= 2 &&
                        sb.charAt(len - 1) == chars[i] &&
                        sb.charAt(len - 2) == chars[i]) {
                    continue;
                }

                if (best == -1 || count[i] > count[best])
                    best = i;
            }

            if (best == -1)
                break;

            sb.append(chars[best]);
            count[best]--;
        }

        return sb.toString();
    }
	
	
	
	public static String longestDiverseString(int a, int b, int c) {
		int[][] data = new int[3][2];
		data[0][0] = a;
		data[0][1] = 'a';
		data[1][0] = b;
		data[1][1] = 'b';
		data[2][0] = c;
		data[2][1] = 'c';
		Arrays.sort(data, (a1, b1) -> Integer.compare(b1[0], a1[0]));

		/*
		System.out.println();
		System.out.println("--- SORTED ---");
		for (int i = 0; i < data.length; i++) {
			System.out.println((char) data[i][1] + " - " + data[i][0]);
		}
		*/

		int distLen = data[0][0] > 2 ? (data[0][0] / 2) + 1 : data[0][0];
		String[] dist = new String[distLen];
		for (int distI = 0; distI < distLen; distI++) {
			dist[distI] = "";
			if (data[0][0] > 0) {
				char c1 = (char) data[0][1];
				if (data[0][0] > 2) {
					dist[distI] += "" + c1 + c1;
					data[0][0] -= 2;
				} else {
					dist[distI] += "" + c1;
					data[0][0]--;
				}
			}
		}

		int dataIndex = 1;
		int distI = 0;
		while (distI < distLen) {
			if (data[dataIndex][0] == 0) {
				dataIndex++;
				if (dataIndex == 3) {
					break;
				} else {
					continue;
				}
			}

			if (data[dataIndex][0] > 0) {
				char c1 = (char) data[dataIndex][1];
				if (data[dataIndex][0] > (distLen - distI)) {
					dist[distI] += "" + c1 + c1;
					data[dataIndex][0] -= 2;
				} else {
					dist[distI] += "" + c1;
					data[dataIndex][0]--;
				}
			}
			distI++;

			if (distI == distLen) {
				distI = 0;
				if (dataIndex == 3) {
					break;
				}
			}
		}

		/*
		System.out.println();
		System.out.println("--- DISTRIBUTIONS ---");
		for (int l1 = 0; l1 < distLen; l1++) {
			System.out.println(dist[l1]);
		}
		System.out.println();
		*/

		StringBuilder sb = new StringBuilder();
		for (int l = 0; l < distLen; l++) {
			sb.append(dist[l]);
			if (dist[l].length() == 2 && dist[l].charAt(0) == dist[l].charAt(1)) {
				break;
			}
		}

		return sb.toString();
	}

}
