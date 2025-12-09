package programs;

import java.util.*;

public class OccuranceOfCharacter {

	public static void main(String[] args) {
		String str = "aaabbccdfghhkkk";
		Map<Character,Integer> m = new HashMap<Character,Integer>();
		for(int i=0;i<str.length();i++) {
			Character ch = str.charAt(i);
			if(m.containsKey(ch)) {
				int value = m.get(ch);
				m.put(ch, value+1);
				
			}else {
				m.put(ch, 1);
			}
		}
		System.out.println(m);
	}

}
