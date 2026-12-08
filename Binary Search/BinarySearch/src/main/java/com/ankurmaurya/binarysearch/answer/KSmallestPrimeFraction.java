package com.ankurmaurya.binarysearch.answer;

import java.util.Arrays;
import java.util.PriorityQueue;

import com.ankurmaurya.binarysearch.utility.Utilities;

/*
 * 
 * K-th Smallest Prime Fraction
 * 
 * Type : Medium
 * 
 * 
 * You are given a sorted integer array arr containing 1 and prime numbers, where all the integers of arr are unique. 
 * You are also given an integer k.
 * 
 * For every i and j where 0 <= i < j < arr.length, we consider the fraction arr[i] / arr[j].
 * 
 * Return the kth smallest fraction considered. Return your answer as an array of integers of size 2, 
 * where answer[0] == arr[i] and answer[1] == arr[j].
 * 
 * 
 * 
 * Example 1:
	Input: arr = [1,2,3,5], k = 3
	Output: [2,5]
	Explanation: The fractions to be considered in sorted order are:
				 1/5, 1/3, 2/5, 1/2, 3/5, and 2/3.
				 The third fraction is 2/5.
	
   Example 2:
	Input: arr = [1,7], k = 1
	Output: [1,7]
 * 
 * 
 * 
 * Constraints:
 *   2 <= arr.length <= 1000
 *   1 <= arr[i] <= 3 * 10power4
 *   arr[0] == 1
 *   arr[i] is a prime number for i > 0.
 *   All the numbers of arr are unique and sorted in strictly increasing order.
 *   1 <= k <= arr.length * (arr.length - 1) / 2
 *  
 *  
 * Follow up: Can you solve the problem with better than O(n2) complexity?
 * 
 * 
 * Solution:
 * 
 * First Solution: Priority Queue [548ms Beats-16.02%, 126.84MB Beats-13.51%]
 *  Time Complexity  : O(Npower2 * logN)
 *  Space Complexity : O(Npower2)
 *  
 *  
 * Second Solution: Binary Search + Brute Force   [58ms Beats-77.67%, 43.06MB Beats-99.03%]
 *  Time Complexity  : O(Npower2 * log(1/e))
 *  Space Complexity : O(1)
 *  
 *  Intuition : Binary Search On Answer + Brute Force Lookup
 *   As there was condition that for the fraction 'arr[i] / arr[j]' where '0 <= i < j < arr.length' should only  
 *   be considered and as the given array was sorted the numerator will always be smaller than denominator so the 
 *   fraction values will always lie between 0.0 to 1.0 and as we know that when we have some values which is in 
 *   strictly increasing or decreasing order we can easily apply Binary Search (BS) to find the solution through 
 *   BS on answer technique.
 * 
 * 
 * Third Solution: Binary Search + Two Pointer  [30ms Beats-77.67%, 43.59MB Beats-90.10%]
 *  Time Complexity  : O(N * log(1/e))
 *  Space Complexity : O(1)
 *  
 *  Intuition : Binary Search On Answer + Two Pointer Lookup
 *   Since second solution used Binary Search to find the value but to find all the possible values between the 
 *   selected mid value it was using Brute Force which was not that efficient and further improvements was possible.
 *   As mid value I was guessing I just have to find all the values a[i]/a[j] <= mid which would hint me where i have 
 *   to move in the answer space but if we are going to look at the expression we can change the above expression as
 *   a[i]/mid <= a[j] i.e a[j] >= a[i]/mid where my going through the expression we just have to find the value of a[j]
 *   where a[j] >= a[i]/mid, So we just have to search the same given array linearly which will reduce the time complexity
 *   and improve the overall runtime of the program by using Two Pointer technique we can achieve.
 * 
 * 
 * 
 */


public class KSmallestPrimeFraction {

	public static void main(String[] args) {
		solution(new int[] {1,2,3,5}, 3, new int[] {2,5});
		solution(new int[] {1,7}, 1, new int[] {1,7});
		solution(new int[] {1,13,17,59}, 6, new int[] {13,17});
		solution(new int[] {1,7,23,29,47}, 8, new int[] {23,47});
		solution(new int[] {1,2,11,37,83,89}, 11, new int[] {11,37});
		
		solution(new int[] {1,3,67,97,173,263,307,383,479,797,823,827,853,1039,1063,1291,1543,1669,1901,1987,2017,2029,2063,2089,2351,2381,2459,2531,2539,2647,2801,2851,3067,
				            3221,3257,3499,3761,3833,3853,3863,3923,4021,4157,4231,4349,4451,4567,4583,4729,4969,5077,5147,5441,5591,5827,5897,6043,6079,6257,6301,6361,6473,6653,6737,
				            6791,6803,6949,7369,7481,7499,7643,7829,7949,8311,8539,8831,8969,9181,9337,9749,9851,9887,10069,10141,10271,10781,10831,11059,11113,11239,11279,11411,11489,
				            11549,11621,11953,12041,12377,12421,12497,12763,12823,12953,12973,13147,13679,13997,14011,14029,14051,14489,14593,14621,15199,15391,15559,15607,15641,15649,
				            15749,16067,16073,16831,17327,17449,17627,17921,18047,18149,18257,18289,18367,18539,18743,18839,19433,19483,19541,19813,19861,20047,20233,20533,20753,21179,
				            21401,21517,21611,21863,22039,22157,22727,22739,22861,23021,23159,23173,23297,23447,23669,23671,23801,23831,23857,23893,23981,23993,24071,24247,24533,24547,
				            24709,25031,25033,25117,25261,25321,25453,25469,25903,26227,26297,26713,27277,27431,27941,28351,28687,28697,28859,28901,28933,29129,29147,29207,29209,29401,
				            29587,29741,29881}, 10453, new int[] {12953,29881});
	    
		solution(new int[] {1,13,17,59}, 6, new int[] {13,17});
		
	}
	
	
	public static void solution(int[] nums, int k, int[] answer) {
		Utilities.printElements(nums);
		System.out.println("K - " + k);
		int[] result = kthSmallestPrimeFractionBinary(nums, k);
		System.out.print("Result : ");
		Utilities.printElements(result);
		System.out.println("Assert   : "+ Arrays.equals(result, answer));
		if(!Arrays.equals(result, answer)) {
			System.out.print("Expected : " + ((double)answer[0]/answer[1]) +" - ");
			Utilities.printElements(answer);
		}
		System.out.println();
    }
	
	
	
	public static int[] kthSmallestPrimeFractionBinary(int[] arr, int k) {
		double low = 0.0;
		double high = 1.0;
		
		//System.out.println("Array Size : "+ arr.length);
		//int runCount = 1;
		while(low<=high) {
			double mid = low + (high - low)/2;
			
			PrimeFractionBinary pfb = getPrimeFractionTwoPointer(arr, mid);
			//System.out.println("low - "+low + ", high - " + high + ", mid - " + mid);
			//System.out.println(pfb);
			if(pfb.getCount() == k) {
				//System.out.println("Run Count : "+ runCount);
				return new int[] {pfb.getNumi(), pfb.getNumj()};
			}
			 
			if(pfb.getCount() > k) {
				high = mid;
			} else {
				low = mid;
			}
			//runCount++;
		}
		
		return null;
	}
	
	
	private static PrimeFractionBinary getPrimeFractionTwoPointer(int[] arr, double fractionValue) {
		/*
		 * a[i]/a[j] <= mid 
		 * 
		 * a[j] >= a[i]/mid   OR   a[i]/mid <= a[j]
		 * 
		 */
		int len = arr.length;
		int numi = 0;
		int numj = 0;
		int count = 0;
		double floorMax = 0.0;
		for(int i = 0; i<(len-1); i++) {
			double jValue = (double)arr[i]/fractionValue;
			int j = len-1;
			while(j>i && arr[j]>jValue) {
			 // System.out.println("J - " + jValue + ", i - " + arr[i] + ", j - " + arr[j]);
			  double fValue = (double)arr[i]/arr[j];
			  if(fValue >= floorMax) {
				  floorMax = fValue;
				  numi = arr[i];
				  numj = arr[j];
			  }
			  count++;
			  j--;
			}
		}

		return new PrimeFractionBinary(count, numi, numj);
	}
	
	
	private static PrimeFractionBinary getPrimeFractionLoopIProductJ(int[] arr, double fractionValue) {
		int len = arr.length;
		
		//a[i]/a[j] <= mid  ->  a[j] >= a[i]/mid
		int numi = 0;
		int numj = 0;
		int count = 0;
		double floorMax = 0.0;
		for(int i = 0; i<(len-1); i++) {
			int j = i+1;
			
			while(j<=len-1) {
				double fValue = (double)arr[i]/arr[j];
				if(fValue<=fractionValue) {
					if(fValue > floorMax) {
						floorMax = fValue;
						numi = arr[i];
						numj = arr[j];
						System.out.println("F - " + fValue + ", i - " + numi + ", j - " + numj);
					}
					count++;
				}
				j++;
			}
		}
		return new PrimeFractionBinary(count, numi, numj);
	}
	
	
	public static int[] kthSmallestPrimeFractionHeap(int[] arr, int k) {
	      PriorityQueue<PrimeFractionHeap> lowestFractionQueue = new PriorityQueue<>((a,b)->{
	        return Double.compare(a.getFraction(), b.getFraction());   
	      });

	      for(int i=0; i<(arr.length-1); i++) {
	        int j=i+1;
	        while(j<arr.length) {
	          lowestFractionQueue.offer(new PrimeFractionHeap(arr[i], arr[j]));
	          j++;
	        }
	      }
	      //System.out.println("Q -- " + lowestFractionQueue.size());

	      int[] answer = new int[] {0, 0};  
	      while(k > 0) {
	    	PrimeFractionHeap pf = lowestFractionQueue.poll();
	        //System.out.println(pf.getNumi() +" / " + pf.getNumj() + " = " +pf.getFraction());
	        answer = new int[] {pf.getNumi(), pf.getNumj()};
	        k--;
	      }
	      return answer;
	 }
	
}



class PrimeFractionBinary {
	
	private int count;
    private int numi;
    private int numj;
    private double fraction;
   

    public PrimeFractionBinary(int count, int numi, int numj) {
       this.count = count;
       this.numi = numi;
       this.numj = numj;
       this.fraction = 0.0;
       if(numi>0 && numj>0) {
    	   this.fraction = (double)numi/numj;  
       }
    }

    public int getCount() {
        return count;
    }
    
    public int getNumi() {
        return numi;
    }

    public int getNumj() {
        return numj;
    }

    public double getFraction() {
        return fraction;
    }
    
    @Override
	public String toString() {
		return "[count=" + count + ", i=" + numi + ", j=" + numj + ", fraction=" + fraction + "]";
	}

}



class PrimeFractionHeap {

    private int numi;
    private int numj;
    private double fraction;

    public PrimeFractionHeap(int numi, int numj) {
       this.numi = numi;
       this.numj = numj;
       this.fraction = ((double)numi/numj);
    }

    public int getNumi() {
        return numi;
    }

    public int getNumj() {
        return numj;
    }

    public double getFraction() {
        return fraction;
    }

}



