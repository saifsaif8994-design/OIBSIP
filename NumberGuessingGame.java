    import java.util.Scanner;
    import java.util.Random;
    public class NumberGuessingGame {
        public static void main(String[]args){

            Scanner sc = new Scanner(System.in);
            Random random = new Random();

            System.out.println("========Number Guessing Game========");
            String playAgain ;
            int totalScore = 0;
            do {
            int choice ;
            
            do {

            System.out.println("Select the difficulty level");
            System.out.println("1. Easy ");
            System.out.println("2. Medium");
            System.out.println("3. Hard");
            System.out.println("Enter your choice :");

            if(!sc.hasNextInt()){
                System.out.println("Invalid input! Please enter 1, 2 or 3.");
                sc.next();
                choice = 0;
            }
            else{
                choice = sc.nextInt();

            }
    
            if ( choice <1 || choice>3){
                System.out.println("Invalid choice!, Please try again ");
            }
        } while(choice<1  || choice>3);
            int maxNumbers = 0;
            int maxAttempts = 0;

            if ( choice ==1) {
                maxNumbers = 50;
                maxAttempts = 10;
            }
            else if ( choice == 2){
                maxNumbers = 100;
                maxAttempts = 7;
            }
            else  if ( choice == 3){
                maxNumbers = 200 ;
                maxAttempts = 5;
            }
            


            
                System.out.println("Guess a  number between 1 and " +  maxNumbers);
                int secretNumber =random.nextInt(maxNumbers)+ 1;
                int attempts= 0;
                int guess=0;
                
                
                while(attempts<maxAttempts){
                    System.out.println("Enter a guess");

                    if(!sc.hasNextInt()){
                        System.out.println("Invalid input! Please enter a number");
                        sc.next();
                        continue;
                    }
                    guess =sc.nextInt();

                    if(guess <1 || guess >maxNumbers){
                        System.out.println("invalid guess! Enter a number between 1 and "+ maxNumbers);
                        continue;
                    }
                    attempts ++;
                    if( guess== secretNumber){
                        System.out.println("Congratulations!, Correct guess");
                        
                        int score = 110 -(attempts * 10);
                        System.out.println("Your score is : "+ score);
                        totalScore += score ;
                        break;
                    }
                    else if (guess >secretNumber){
                        System.out.println("Too high!");
                    }
                    else {
                        System.out.println("Too low!");
                        
                    }
                }
                
                if (attempts==maxAttempts && guess !=secretNumber){
                    System.out.println("GAME OVER:"+ "secretNumber is :"+ secretNumber);
                    System.out.println("your score is : 0");

                }
                do{
                System.out.println("Do you want to play again? (yes/no)");
                playAgain = sc.next();

                if(!playAgain.equalsIgnoreCase("yes") && !playAgain.equalsIgnoreCase("no")){
                    System.out.println("Invalid input! Please enter yes or no.");
                }
                }while(!playAgain.equalsIgnoreCase("yes") && !playAgain.equalsIgnoreCase("no"));
            }while(playAgain.equalsIgnoreCase("yes"));

            System.out.println("================================");
            System.out.println("GAME SESSION OVER!");
            System.out.println("Your total score is :" + totalScore);
        sc.close();
            
        }

}


