import java.util.Scanner;
import java.util.Random;

public class Lab4Shell
{
	public static void main(String[] args)
	{
		// declare and create variables
		int userProbType, probType, level;
		int op1=0, op2=0, correctAnswer=0, studentAnswer;
		int numCorrect;
		Random random = new Random();
		Scanner input = new Scanner(System.in);
		boolean playAgain = true;

		// loop until student wants to end game
		do
		{
			System.out.println("Enter number 1 or 2 for level: ");
			 level = input.nextInt();
			while (level != 1 && level !=  2)
			{
			System.out.println("Invalid number, please try again");
			level = input.nextInt();
			};
            System.out.println("Enter problem type (1-Addition, 2-Subtraction, 3-Multiplication, 4-Division, 5-Random): ");
			int type = input.nextInt();
			while (level < 1 || level > 5)
			{
			System.out.println("Invalid number, please try again");
			level = input.nextInt();
			}
        
	

			// initialize numCorrect to 0
            numCorrect = 0;

			// loop 10 times
			for (int i = 1; i <= 10; i++)
			{
				// get the probType for this problem based on the userProbType
                if (type ==5)
                    probType = random.nextInt(4) + 1;
                else
                    probType = type;

				// generate problem

				switch (level)
				{
                    case 1:
                        op1 = random.nextInt(9);
                        op2 = random.nextInt(9);
                        break;
                    case 2:
                        op1 = random.nextInt(99);
                        op2 = random.nextInt(99);
                        break;
                
				}

				// make sure operands are OK
                    if (type == 2 || type == 4)
                    { while (op1 < op2 || (type == 4 && op2 == 0)) 
                        {
                            op1 = random.nextInt(op1 +1);
                            op2 = random.nextInt(op2 +1);
                        }
                    }

				// display problem and calculate the correct answer
				switch (probType)
				{
                    case 1:
                        System.out.print("What is " + op1 + " + " + op2 + "? ");
                        correctAnswer = op1 + op2;
                        break;
                    case 2:  
                        System.out.print("What is " + op1 + " - " + op2 + "?");
                        correctAnswer = op1 - op2;
                        break;
					case 3:
						System.out.print("What is " + op1 + " * " + op2 + "?");
						correctAnswer = op1 * op2;
						break;
					case 4: 
						System.out.print("What is " + op1 + "/" + op2 + "?");
						correctAnswer = op1/op2;
						break;

				}

				// get student answer
			    studentAnswer = input.nextInt();

				// check answer, give feedback, update numCorrect

				String[] positiveFeedback = {
                "Great job!",
				"Correct! You're on fire!",
				"Nice work — keep it up!"};

				String[] negativeFeedback = {
    			"Oops, not quite. Try the next one!",
    			"Incorrect — but don't give up!",
    			"That's not right. You'll get the next one!"};

				if (correctAnswer == studentAnswer){
					System.out.println(positiveFeedback[random.nextInt(positiveFeedback.length)]);
					numCorrect++;
				}
				else {
					System.out.println(negativeFeedback[random.nextInt(negativeFeedback.length)]);
				}

			}

			// display number correct
			System.out.println("You got " + numCorrect + " right!");

			// ask if user wants to play again
			System.out.print("Do you want to play again? (yes/no): ");
            String response = input.next();
			if( response.equalsIgnoreCase("yes") ){
				playAgain = true;
			}
			else{
				playAgain = false;
			};

		} while (playAgain == true);{
			
		};
	}
}