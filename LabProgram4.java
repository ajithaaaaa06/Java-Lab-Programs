package LabPrograms;

public class LabProgram4 {
		public static void main(String[] args) {
			String strLiteral = "Hey Acharya";
			System.out.println("String created using a string literal: " + strLiteral);
			char[]charArray= {'A','c','h','a','r','y','a'};
			String strFromArray=new String(charArray);
			System.out.println("String created from a character array: "+strFromArray);
			String strFromArraySubset=new String (charArray,0,3);
			System.out.println("String created from a subset of a character array: "+strFromArraySubset);
			String originalStr="Information Science and Engineering";
			String copiedStr=new String(originalStr);
			System.out.println("String created from another string: "+copiedStr);
	        StringBuilder stringBuilder=new StringBuilder("Acharya");
	        String strFromBuilder=new String(stringBuilder);
	        System.out.println("String created using stingBuilder: "+strFromBuilder);
	    	byte[]byteArray= {65,99,104,97,114,121,97};
	    	String strFromByteArray=new String(byteArray);
	    	System.out.println("String created from byte array: "+strFromByteArray);
		}
}