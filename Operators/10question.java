class concept_example {
        public static void main(String [] args) {

			// Employee details
			int totalWorkingDays = 30;
                        int daysPresent = 26;
                        int completedTasks = 45;
                        int expectedTasks = 40;
                        int behaviorRating = 8; // Rating out of 10
                        boolean bonusEligible = false;

                        // 1. Unary Operators
                        int leavesTaken = totalWorkingDays - daysPresent;  // Positive
                        int negativeRating = -behaviorRating;              // Negative
                        int extraTasks = ++completedTasks - expectedTasks; // Pre-increment

                       // 2. Arithmetic Operators (Binary)
                       int workHoursPerDay = 8;
                       int totalWorkHours = workHoursPerDay * daysPresent;
                       int pendingTasks = expectedTasks - completedTasks;
                       double efficiency = ((double) completedTasks / expectedTasks) * 100;

                       // 3. Relational Operators
                       boolean metTaskTarget = completedTasks >= expectedTasks;
                       boolean excellentBehavior = behaviorRating > 7;

                       // 4. Logical Operators
                       if(metTaskTarget && excellentBehavior){
			       bonusEligible = true;
		       }
		       
		       // 5. Bitwise Operators
                       int performanceScore = (completedTasks & 0x0F) | (behaviorRating << 4);  // Example of AND and LEFT SHIFT

                       // 6. Assignment Operators
                       int salary = 50000;
                       salary += bonusEligible ? 5000 : 0; // Bonus if eligible

                       // 7. Ternary Operator
                       String performanceLevel = (efficiency > 90) ? "Excellent " :
			       (efficiency > 75) ? "Good " :
			       (efficiency > 50) ? "Average " : "Needs Improvement ";
		       
		       // Displaying Results
		       System.out.println("\n--- Employee Performance Evaluation ---");
                       System.out.println("Total Work Hours: " + totalWorkHours + " hours");
                       System.out.println("Tasks Completed: " + completedTasks + " (Extra Tasks: " + extraTasks + ")");
                       System.out.println("Behavior Rating: " + behaviorRating + "/10");
                       System.out.println("Efficiency: " + efficiency + "%");
                       System.out.println("Performance Level: " + performanceLevel);
                       System.out.println("Bonus Eligibility: " + bonusEligible);
                       System.out.println("Final Salary (with bonus if eligible): ₹" + salary);
                       System.out.println("Bitwise Performance Score: " + performanceScore);
    }
}
