/*
2 How do you swap two numbers without using a third variable in Java
*/


class swapnumberwithoutextravar{
	static void swap(int a,int b){
		 b=a+b;
		a=b-a;
		b=b-a;
		System.out.println("a"+ a+" b"+b);
	}
	public static void main(String[] argus){
		int a=20;
		int b=10;
		swap(a,b);
	}
	
}