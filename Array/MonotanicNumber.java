class MonotanicNumber{
	public static void main(String[] args) {
		

		int[]a = {10,8,30,40,50};
		int count1=1;
		int count2=1;

		for(int i=0;i<a.length-1;i++){
			if(a[i]>a[i+1] ){
				count1++;	
			}
			else {
				count2++;
			}
		
		}
		if(count1==a.length|| count2==a.length){
			System.out.println("MonotanicNumber");
		}
		else{
			System.out.println("Not MonotanicNumber");
		}
	


		// int[]a = {10,8,30,40,50};
		// boolean inc = true;
		// boolean dec = true;
		// for(int i =0;i<a.length-1;i++){
		// 	if(a[i]>a[i+1]){
		// 		inc= false;
		// 		dec = false;
		// 	}

		// }
		// 	if(inc||dec){
		// 		System.out.println("mono");
		// 	}
		// 	else{
		// 		System.out.println("not mono");
		// 	}
		}
}