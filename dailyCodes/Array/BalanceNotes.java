public class Balance_Notes {
	
	public static void calculateNotes(int amount) {
		
		int[] notes = {500, 200, 100, 50, 20, 10};
                int totalNotes = 0;

                System.out.println("Amount : " + amount);
                System.out.println("----------------------");
		
		
		for (int i = 0; i < notes.length; i++) {
			
			int note = notes[i];
                        int count = amount / note;
			
			System.out.println(note + " x " + count + " = " + (note * count));
			
			if (count > 0) {
				
				totalNotes += count;
				amount = amount % note;
			}
		}
		
		System.out.println("----------------------");
                System.out.println("Remaining Balance : " + amount);
                System.out.println("Total Notes : " + totalNotes);
	}
	
	public static void main(String[] args) {
		
		int amount = 6750;
		calculateNotes(amount);
	}
}
