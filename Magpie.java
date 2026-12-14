/**
 * A program to carry on conversations with a human user.
 * Code adapted from work by the College Board.
 * 
 * You will be modifying this program in the Magpie Lab Part One (activities 1-3)
 *  and Magpie Lab Part Two (activities 4-5) lessons.
 * You do not need to start over for each part or activity.
 *
 * @author < your name >
 * @version < date >
 *
 */
public class Magpie
{
    
    /**
    * Get a default greeting 	
    * @return a greeting
    */
   public String getGreeting()
   {
       return "Hello, let's talk. Type in \"Bye\" to end our chat.";
   }
    

    /**
     * Gives a response to a user statement
     * 
     * @param statement the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
    	// you will be modifying this method throughout the lab
    	
       String response = "";
       response = getRandomResponse();       
       if (findPhrase(statement, "math", 0) >= 0|| findPhrase(statement, "science", 0) >= 0)
        {
            response = "Is that your favorite class?";
        }
        else if (findPhrase(statement, "Packer High School", 0) >= 0)
        {
            response = "Packer High School is the best school!";
        }
        else if (findPhrase(statement, "pizza", 0) >= 0)
        {
            response = "Pizza is the best. What toppings do you like?";
        }
        else if (findPhrase(statement, "I want", 0) >= 0)
        {
            response = transformIWantStatement(statement);
        }
        else if (findPhrase(statement, "Would you like to", 0) >= 0)
        {
            response = transformWouldYouLikeStatement(statement);
        }
        else
        {
            response = getRandomResponse();
        }
        return response;
    }

    
    /**
     * Pick a default response to use if nothing else fits.
     * @return a non-committal string
     */
    private String getRandomResponse()        
    {
    	// you will be modifying this method throughout the lab
    	
    	final int NUMBER_OF_RESPONSES = 6;
    	int whichResponse = (int)(Math.random() * 3);              
        String response = "";

        if (whichResponse == 0)
        {
            response = "Interesting.";
        }
        else if (whichResponse == 1)
        {
            response = "Okay.";
        }
        else if (whichResponse == 2)
        {
            response = "I haven't heard that before.";
        }
        else if (whichResponse == 3)
        {
            response = "What else could you tell me about that?";
        }
        else if (whichResponse == 4)
        {
            response = "Hmm, go on.";
        }
        else if (whichResponse == 5)
        {
            response = "Why do you say that?";
        }
        return response;
    }
    
    /**
     * Search for one word in phrase. The search is not case
     * sensitive. This method will check that the given goal
     * is not a substring of a longer string (so, for
     * example, "I know" does not contain "no").
     * @param statement the string to search
     * @param goal the string to search for
     * @param startPos the character of the string to begin the
     *            search at
     * @return the index of the first occurrence of goal in
     *            statement or -1 if it's not found
     */
     private int findPhrase(String statement, String goal, int startPos)
     {
        String phrase = statement.trim().toLowerCase();
        goal = goal.toLowerCase();

        // The only change to incorporate the startPos is in
        // the line below
        int position = phrase.indexOf(goal, startPos);

        // Refinement--make sure the goal isn't part of a
        // word
        while (position >= 0)
        {
           // Find the string of length 1 before and after
           // the word
           String before = " ", after = " ";
           if (position > 0)
           {
              before = phrase.substring(position - 1, position);
           }
           if (position + goal.length() < phrase.length())
           {
              after = phrase.substring(position + goal.length(), position + goal.length() + 1);
           }

           // If before and after aren't letters, we've
           // found the word
           if (((before.compareTo("a") < 0) || (before.compareTo("z") > 0)) // before is not a letter
               && ((after.compareTo("a") < 0) || (after.compareTo("z") > 0)))
           {
              return position;
           }

           // The last position didn't work, so let's find
           // the next, if there is one.
           position = phrase.indexOf(goal, position + 1);
        }
        return -1;
     }
    
    /**
     * Take a statement with "I want ." and transform it 
     * into "I would like , too!"
     * @param statement the user statement, assumed to contain 
     *            "I want"
     * @return the transformed statement
     */
    private String transformIWantStatement(String statement)
    {
       // Your code for Magpie Part 1: Activity 3 Part b goes here
       statement = statement.trim();
       
       String lastCharacter = statement.substring(statement.length()-1);
       if(lastCharacter.equals(".")){
           statement = statement.substring(0,statement.length() -1);
       }
       
       int psn = findPhrase(statement,"I want",0);
       String restOfStatement=statement.substring(psn+6).trim();
       return "I would like" + restOfStatement + ",too!";
       
     
    }


    /**
     * Take a statement with "Would you like to  with me?" 
     * and transform it into 
     * "When would you like me to  with you?"
     * @param statement the user statement, assumed to contain "Would 
     *            you like to" and "with me"
     * @return the transformed statement
     */
    private String transformWouldYouLikeStatement(String statement)
    {
       statement = statement.trim();

        String lastChar = statement.substring(statement.length() - 1);
        if (lastChar.equals("?"))
        {
            statement = statement.substring(0, statement.length() - 1);
        }
    
        int psnOfWould = findPhrase(statement, "Would you like to", 0);
        int psnOfMe = findPhrase(statement, "with me", psnOfWould + 17);
    
        if (psnOfMe < 0)
        {
            return getRandomResponse();
        }

        String restOfStatement = statement.substring(psnOfWould + 17, psnOfMe).trim();
        return "When would you like me to " + restOfStatement + " with you?";
    }
    
    /**
     * Take a statement with "I dislike ." and transform 
     * it into "You said, 'I dislike '? What do you dislike 
     * about it?"
     * @param statement the user statement, assumed to contain "I 
     *             dislike"
     * @return the transformed statement
     */
    private String transformIDislikeStatement(String statement)
    {
       // Your code for Magpie Part 2: Activity 4 Part a goes here
       return ""; // Modify this statement to return the correct String
     }
    
}