
public class Main {
	 public static void main(String[] args) { 
		 System.out.println(BookInfo.isValidTitle("Java 入門")); // true 
		 System.out.println(BookInfo.isValidTitle("")); // false 
		 System.out.println(BookInfo.isValidTitle(null)); // false 
		 System.out.println(BookInfo.DEFAULT_TITLE); // 不明なタイトル 
	 }
}
