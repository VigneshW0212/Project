package pack.collections;

public class Array1D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] marks = {78,88,96,98,52};
		
		int classTotal =0;
		
		for(int i=0;i<marks.length;i++) {
			System.out.println("Student"+(i+1)+":"+marks[i]);
			classTotal += marks[i];
		}
		
		double classAverage = classTotal / marks.length;
		System.out.println(" Total marks :"+classTotal);
		System.out.println(" Class Average :"+ classAverage);
	}

}
