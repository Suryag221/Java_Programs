class CountAllChar{
	public static void main(String[] args) {

	// 	String str = "HeLlo"; 
	// 		String ch1 =String.valueOf(str.charAt(i));
	// 		for(int j=i+1;j<str.length();j++)
	// 		{ 
	// 			if(str.charAt(i)==str.charAt(j))
	// 			{ 
	// 				count++;
	// 				String ch =String.valueOf(str.charAt(j));
	// 				str = str.replace(ch," ");
	// 			}
	// 		}
	// 		if(!ch1.equals(" "))
	// 			System.out.println(ch1+"---> "+count);
	// 	}
	// }

	// public static void main(String[] args) {
	// 	String s1 = "hello";
	// 	char[] ch = s1.toCharArray();
		
	// 	for(int i =0; i<ch.length;i++){
	// 		int count = 1;
	// 		for(int j = i+1;j<ch.length;j++){
	// 			if(ch[i]==ch[j]){
	// 				count++;
	// 				ch[j] = ' ';
	// 			}
	// 		}
	// 		if(ch[i]!=' ')
	// 		System.out.println(ch[i] + " "+count);
	// 	}
	// }

		String s="banana";
		LinkedHashMap<Character,Integer> map=new LinkedHashMap();
		for(Character ch: s.toCharArray){
			if(map.ContainsKey(ch))
		}