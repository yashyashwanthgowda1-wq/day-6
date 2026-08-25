package day6;

public class stringbuilder {
	    public static void main(String[] args) {
	        StringBuilder text = new StringBuilder("Hello");
	        text.append(" World");
	        System.out.println("After append: " + text);
	        text.insert(6, "Beautiful ");
	        System.out.println("After insert: " + text);
	        text.reverse();
	        System.out.println("After reverse: " + text);
	    }
	}