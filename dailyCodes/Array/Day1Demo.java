public class Day1Demo {

	public static void main(String args[]) {

		int ages[] = {18, 17, 16, 21, 26};

		System.out.println(ages[0]);

		System.out.println(ages);  /*    This is not the memory address. It is the default string representation:
                                                 [I → integer array (I = int)
                                                 @
                                                 5acf9800 → hash code in hexadecimal */

		System.out.println(System.identityHashCode(ages));     //     1523554304
                System.out.println(Integer.toHexString(System.identityHashCode(ages)));       //       5acf9800
                
		Student[] students = {  new Student(1), new Student(2)   };
		System.out.println(students[0]);   //       Student@5acf9800    
	        
		//   These are also not memory addresses—they are the object's default toString() representation (ClassName@hashCode).
		System.out.println(ages.length-1);

		for( int i = 0; i <= ages.length-1; i++) {
			System.out.println(ages[i]);
		}
	}
}

class Student {
    int id;

    Student(int id) {
        this.id = id;
    }
}
