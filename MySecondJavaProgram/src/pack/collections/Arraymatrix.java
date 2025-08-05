package pack.collections;

public class Arraymatrix {

	public static  void main(String[] args) {
		
		int[][] numbers = {{1,2,3},{4,5,6 },{7,8,9}};
	
		for(int j=0;j<numbers.length;j++) {
		 for(int i=0;i<numbers.length;i++) {
		 System.out.print(numbers[j][i]+" ");
		}
		 System.out.println();
	}
}
}
