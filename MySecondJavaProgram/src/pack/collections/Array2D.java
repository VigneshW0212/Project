package pack.collections;

public class Array2D {

	public static void main(String[] args) {
		
		int[][] marks = {
				{80,90},
				{60,50},
				{70,75}
		};
		System.out.println("Total Marks of Each Student :");
		for(int i=0;i<marks.length;i++) {
			int total = 0;
			for(int j=0;j<marks[i].length;j++) {
				total += marks[i][j];
			}
			System.out.println("Student"+(i+1)+":"+ total);
		}
		
		System.out.println("All marks of Students :");
		for(int i=0;i<marks.length;i++) {
			for(int j=0; j<marks[i].length;j++) {
				
				System.out.print(marks[i][j]+" ");
			}
			System.out.println();
		}

	}

}
