package com.ankurmaurya.greedy.arrangement.maxfrequency;


/*
 * 
 * Reorganize String
 * 
 * 
 * Type : Medium
 * 
 * 
 * 
 * Given a string s, rearrange the characters of s so that any two adjacent characters are not the same.
 * Return any possible rearrangement of s or return "" if not possible.
 * 
 * 
 * Example 1:
	Input: s = "aab"
	Output: "aba"

   Example 2:
	Input: s = "aaab"
	Output: ""
 * 
 * 
 * Constraints:
 * . 1 <= s.length <= 500
 * . s consists of lowercase English letters.
 * 
 * 
 * 
 * Solution:
 *  Time Complexity  : O(N*K)
 *  Space Complexity : O(K)
 * 
 * 
 *  The solution was clear but for efficient and error free implementation I took lot of time, tried multiple 
 *  ways to effectively distribute the string characters but it was failing for one or other test cases used
 *  sorting but distribution method was wrong, then finally by looking at the expected solution and going through
 *  the characters distribution pattern in the answer I figured out the distribution method which was very much
 *  efficient.
 *  This method uses the Max frequency technique with Vertical and Horizontal distribution method to rearrange 
 *  the characters where it first lays all the characters vertically in row wise for the first column then at the
 *  end of the row's max length it moves to second column and starts again from the first row and since it was required 
 *  that no two adjacent characters should be similar it sufficiently distributes in the 2 character distribution array.
 *  
 *  
 *  Learnings : This distribution method can be used where it is required to re-arrange the data sequences efficiently 
 *              in some specific order where this Vertical and Horizontal distribution works very well.
 *    
 *    
 * 
 */


public class ReorganizeString {

	
     public static void main(String[] args) {

    	 solution("aaaaabbbbbccccc", "ababacacacbcbcb");
    	 solution("vdjvevvvs", "vdvevjvsv");
    	 solution("cxmwmmm", "mcmwmxm");
    	 solution("baaba", "ababa");
         solution("aab", "aba");
    	 solution("a", "a");
    	 
    	 solution("baabaa", "");
    	 solution("baabaa", "");
    	 solution("baabaaa", "");
    	 solution("aaab", "");
    	 solution("aaa", "");
    	 solution("aa", "");
    	 
    	 solution("baabab", "ababab");
    	 solution("zzzyyyxwqb", "yzybyqzwzx");
    	 solution("xwqbzzzyyy", "yzybyqzwzx");
    	 solution("aabbcc", "abacbc");
    	 solution("aabbbcc", "babcbca");

    	 solution("tndsewnllhrtwsvxenkscbivijfqnysamckzoyfnapuotmdexzkkrpmppttficzerdndssuveompqkemtbwbodrhwsfpbmkafpwyedpcowruntvymxtyyejqtajkcjakghtdwmuygecjncxzcxezgecrxonnszmqmecgvqqkdagvaaucewelchsmebikscciegzoiamovdojrmmwgbxeygibxxltemfgpogjkhobmhwquizuwvhfaiavsxhiknysdghcawcrphaykyashchyomklvghkyabxatmrkmrfsppfhgrwywtlxebgzmevefcqquvhvgounldxkdzndwybxhtycmlybhaaqvodntsvfhwcuhvuccwcsxelafyzushjhfyklvghpfvknprfouevsxmcuhiiiewcluehpmzrjzffnrptwbuhnyahrbzqvirvmffbxvrmynfcnupnukayjghpusewdwrbkhvjnveuiionefmnfxao", 
    	          "eweweweweweweweweweweweweweueueueueueueueueueueueueueueuhuhuhuhuhuhshshshshshshshshshshshshshshshshshshshphphphpcpcpcpcpcpcpcpcpcpcpcpcpcpcpcrcrcrcrcrcrcrcrcrcrcrcrmrmrmrmrmrmrmxmxmxmxmxmxmxmxmxmxmxmxmxmxmxmxmxmxmgmgvgvgvgvgvgvgvgvgvgvgvgvgvgvgvgvovovovovovovovovonononononononononbnbnbnbnbnbnbnbnbnbnbnbnbnbnbabaiaiaiaiaiaiaiaiaiaiaiaiaiaiaiaiatatatatatftftftftftftftftftftftfdfdfdfdfdfdfdfdfdfdfdydydydydyzyzyzyzyzyzyzyzyzyzyzyzyzyzyjyjyjyjkjkjkjkjkjkjkjklklklklklklklklklklklkqkqkqwqwqwqwqwqwqwqwq");
    	 
	 }
     
     
     
     private static void solution(String s, String answer) {
    	 System.out.println("Input - " + s);
    	 String result = reorganizeString(s);
    	 System.out.println("Result   - " + result);
    	 System.out.println("Expected - " + answer);
    	 //System.out.println("Assert   - " + result.equals(answer));
    	 
    	 //Check the Adjacent Characters for similar Characters
    	 boolean repeated = false;
    	 char[] rArray = result.toCharArray();
    	 for(int x=0; x<rArray.length-1; x++) {
    		 char c1 = rArray[x];
    		 char c2 = rArray[x+1];
    		 if(c1 == c2) {
    			 System.out.println("X - "+ x +", C1 - " + c1 +", C2 - " + c2);
    			 repeated = true;
    			 //break;
    		 }
    	 }
    	 System.out.println("Assert   - " + !repeated);
    	 System.out.println();
     }
     
     
     
     private static int getMaxCharIndex(int[] charFrequency) {
    	 int maxCharFreq = 0;
    	 int maxCharIndex = -1;
    	 for(int ci =0; ci<charFrequency.length; ci++) {
    		 if(charFrequency[ci] > maxCharFreq) {
    			 maxCharFreq = charFrequency[ci];
    			 maxCharIndex = ci;
    		 }
		 }
    	 return maxCharIndex;
     }
	
     
     
	 public static String reorganizeString(String s) {
		  StringBuilder sb = new StringBuilder("");

		  char[] sArray = s.toCharArray();
		  //System.out.println("Length - " + sArray.length);
		  
		  int[] charFrequency = new int[26];
		  for(int c=0; c<sArray.length; c++) {
			  int position = 1*sArray[c] - 'a';
			  charFrequency[position]++;
		  }
		  
		  int distArrayLen = (int) Math.round(1.0*sArray.length/2);
		  int[][] distributionArray = new int[distArrayLen][2];
		  int distributionArrayColumn = 0;
		  int distributionIndex = 0;
		  int runIndex = 0;
		  int charFreqIndex = -1;
		  while(runIndex<sArray.length) {
			  if(distributionIndex == distArrayLen) {
				  distributionIndex = 0;
				  distributionArrayColumn++;
			  }
			  
			  if(charFreqIndex == -1 || 
			     charFrequency[charFreqIndex]==0) {
				  charFreqIndex = getMaxCharIndex(charFrequency);
			  }
			  
			  distributionArray[distributionIndex][distributionArrayColumn] = charFreqIndex + 'a';
			  charFrequency[charFreqIndex]--;
			  
			  runIndex++;
			  distributionIndex++; 
		  }
		  
		  for(int dbi=0; dbi < distributionArray.length; dbi++) {
			  if(distributionArray[dbi][0] == distributionArray[dbi][1]) {
				  return "";
			  }

			  if(distributionArray[dbi][0]>0) {
				  sb.append((char)distributionArray[dbi][0]);
				  //System.out.print((char)distributionArray[ai][0] + "");  
			  }
			  
              if(distributionArray[dbi][1]>0) {
            	  sb.append((char)distributionArray[dbi][1]); 
            	  //System.out.print((char)distributionArray[ai][1] + "");  
			  }
		  }
		  //System.out.println();
		  //System.out.println("Final Length - " + sb.length());
		  
	      return sb.toString();
	  }
	
	
	
}
