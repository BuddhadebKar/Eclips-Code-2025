package Coding_Practice;

public class LeetCode28 {
	    public int strStr(String haystack, String needle) {
	        for(int i = 0; i< haystack.length()-2; i++){
	            String sub = haystack.substring(i,i+3);
	            if(sub.equals(needle)){
	                return 0;
	            }
	        }
	        return -1;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LeetCode28 obj = new LeetCode28();
		System.out.println(obj.strStr("sadbutsad",  "sad"));
	}

}
