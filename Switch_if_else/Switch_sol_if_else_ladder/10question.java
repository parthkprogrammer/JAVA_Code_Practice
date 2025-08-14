import java.util.*;
class Placement_Preparation {
        public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                System.out.println("Placement Preparation Guide");
                System.out.println("Choose the area you want to focus on:");
                System.out.println("1. Coding Practice");
                System.out.println("2. Aptitude & Logical Reasoning");
                System.out.println("3. Core Subjects (OS, DBMS, CN, OOPs)");
                System.out.println("4. Interview Preparation");
                System.out.println("5. Web Development");

                System.out.print("\nEnter your choice (1 to 5): ");
                int choice = scanner.nextInt();
                
		switch(choice){
			case 1:{
				       System.out.println("\n Coding Practice:");
				       System.out.println("- Focus on DSA topics like arrays, linked lists, trees, and graphs.");
				       System.out.println("- Practice daily on platforms like LeetCode, Codeforces, and GeeksforGeeks.");
				       System.out.println("- Solve at least 3 problems daily (easy, medium, and hard).");
				       break;
			}
		        case 2:{
				       System.out.println("\n Aptitude & Logical Reasoning:");
				       System.out.println("- Practice quantitative aptitude, verbal ability, and logical puzzles.");
				       System.out.println("- Use resources like IndiaBix, RS Aggarwal, and PrepInsta.");
				       System.out.println("- Spend 30-45 minutes daily to improve speed and accuracy.");
				       break;
			}
			case 3:{
				       System.out.println("\n Core Subjects Preparation:");
				       System.out.println("- Study OS(scheduling, memory management), DBMS(SQL, transactions), CN(protocols), and OOPs.");
				       System.out.println("- Refer to GeeksforGeeks, Neso Academy, and your class notes.");
				       System.out.println("- Revise key concepts and practice related MCQs.");
				       break;
			}
			case 4:{
				       System.out.println("\n Interview Preparation:");
				       System.out.println("- Prepare HR questions like 'Tell me about yourself' and 'Why this company?'.");
				       System.out.println("- Focus on technical questions related to your core subjects and projects.");
				       System.out.println("- Schedule mock interviews on InterviewBit or Pramp.");
				       break;
			}
			case 5:{
				       System.out.println("\n Web Development:");
				       System.out.println("- Continue working on your MERN stack projects, like the mess management app.");
				       System.out.println("- Practice building CRUD applications and deploy projects on platforms like Render or Vercel.");
				       System.out.println("- Explore advanced topics like authentication and state management.");
				       break;
			}
			default :{
					 System.out.println("\n Invalid choice! Please enter a number between 1 and 5.");
					 break;
			}
                }
                scanner.close();
    }
}
