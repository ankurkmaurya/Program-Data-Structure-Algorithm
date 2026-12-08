package com.ankurmaurya.binarysearch.matrix;

import com.ankurmaurya.binarysearch.utility.Utilities;

/*
 * Search a 2D Matrix II
 * 
 * Type : Medium
 * 
 * Write an efficient algorithm that searches for a value target in an m x n integer matrix matrix. 
 * 
 * This matrix has the following properties:
 *  - Integers in each row are sorted in ascending from left to right.
 *  - Integers in each column are sorted in ascending from top to bottom.
 * 
 * 
 * 
 * Example 1:
	Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
	Output: true
	
   Example 2:
	Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 20
	Output: false
 * 
 * 
 * 
 * Constraints:
 *   m == matrix.length
 *   n == matrix[i].length
 *   1 <= n, m <= 300
 *   -10power9 <= matrix[i][j] <= 10power9
 *   All the integers in each row are sorted in ascending order.
 *   All the integers in each column are sorted in ascending order.
 *   -10power9 <= target <= 10power9
 * 
 * 	
 * Solution:
 *  Time Complexity  : O(N)
 *  space Complexity : O(1)
 *  
 *  
 *  As the Rows and Columns are Sorted in ascending order we can start from the top right position and can
 *  move backward and downward by comparing the target with the position value as all the elements to the
 *  back and above will be smaller than the value of the position element.
 * 
 * 
 */

public class SearchIn2DMatrixII {

	public static void main(String[] args) {

		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 5, true);
		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 30, true);
		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 18, true);
		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 20, false);

		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 20, false);
		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 18, true);
		solution(new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } }, 25, false);

		solution(new int[][] { { -5 }, { 2, 5, 8, 12, 19 } }, -10, false);

	}

	
	private static void solution(int[][] matrix, int target, boolean answer) {
		System.out.print("Input - ");
		Utilities.printElements(matrix);
		System.out.println("Target - " + target);
		boolean result = searchMatrix(matrix, target);
		System.out.println("Result - " + result);
		System.out.println("Assert - " + (result == answer));
		System.out.println();
	}

	
	public static boolean searchMatrix(int[][] matrix, int target) {
		int rowStep = 0;
        int colStep = matrix[0].length-1;
        while(rowStep < matrix.length && colStep >= 0) {
        	int posValue = matrix[rowStep][colStep];
        	if(posValue == target) {
        		return true;
        	}
        	else if(posValue > target) {
        		colStep--;
        	} else {
        		rowStep++;
        	}
        	
        }
        return false;
	}

}


