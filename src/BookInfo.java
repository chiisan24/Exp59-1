
public interface BookInfo {
	String DEFAULT_TITLE = "不明なタイトル";

	static boolean isValidTitle(String title) {
		  if (title == null) {         // null の場合
	            return false;
	        }
	        if (title.isEmpty()) {       // 空文字 の場合
	            return false;
	        }
	        return true;                 // 上記以外はタイトルとして妥当
	    }
	}



