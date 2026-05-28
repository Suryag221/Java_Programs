class MissingEle{
	public static void main(String[] args) {
		int[] a = {1,3,5,6,9,13,25};
		int index = a[0];
		for(int i=0; i<a.length; i++){
			while(index!=a[i]){
				System.out.println(index++);
			}
			index++;
		}
	}
}