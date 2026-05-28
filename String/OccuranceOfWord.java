class OccuranceOfWord{
	public static void main(String[] args) {
		String s = "banana is a fruit banana is a";
		Occur(s);
	}
	public static void Occur(String s){
		String[] ch = s.split("\\s+");
		for(int i=0; i<ch.length-1; i++){
			int count=1;
			for(int j=i+1; j<ch.length; j++){
				if(ch[i].equals(ch[j]) && ch[j]!=" "){
					count++;
					ch[j] = " ";
				}
			}
			if(ch[i]!=" ")
			System.out.println(ch[i] + " ==> " + count);
		}
	}
}