class ThirdMaxArray{
	public static void main(String[] args) {
		int [] a={10,3,40,6,70,2,70};
		System.out.println(FindThirdMin(a));
	}
	public static int FindThirdMin(int []a){
		int Max1=Integer.MIN_VALUE;
		int Max2=Integer.MIN_VALUE;
		int Max3=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++){
			if(a[i]>Max1){
				Max3=Max2;
				Max2=Max1;
				Max1=a[i];
			}
			else if(a[i]>Max2){
				Max3=Max2;
				Max2=a[i];
			}
			else if(a[i]>Max3){
				Max3=a[i];
			}
		}
		return Max3;
	}
}