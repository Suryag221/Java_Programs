class MissingElement{
	public static void main(String[] args) {
		int[]a = {1,2,5,9};
		int index = a[0];

		for(int i =0;i<a.length;i++){
			
			(a[i]!=index){
				System.out.println(index++);
			}
			index++;
		}
	}
}