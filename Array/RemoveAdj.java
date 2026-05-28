class RemoveAdj{
	public static void main(String[] args) {
		String s1 = "AABCCBAACCD";
		char[] ch = s1.toCharArray();
		while(true){
			int count = 0;
			for (int i=0; i<ch.length-1 ;i++ ) {
				if(ch[i]==ch[i+1]){
					ch[i] = ' ';
					ch[i+1] = ' ';
					count++;
				}
				String s2 = "";
				for(int j=0; j<ch.length; j++){
					if(ch[j]!=' ') s2+=ch[j];
				}
				ch = s2.toCharArray();
			}
		if(count==0) break;
		}
		String res = new String(ch);
		System.out.println(res);
	}
}




class RemoveAdj {
    public static void main(String[] args) {
        String s = "ABBACCD";

        while (true) {
            int count = 0;

            for (int i = 0; i < s.length() - 1; i++) {
                if (s.charAt(i) == s.charAt(i + 1)) {

                    // Remove i and i+1 using substring()
                    s = s.substring(0, i) + s.substring(i + 2);

                    count++;
                    break;   // restart checking from beginning
                }
            }

            if (count == 0) break;
        }

        System.out.println(s);
    }
}
