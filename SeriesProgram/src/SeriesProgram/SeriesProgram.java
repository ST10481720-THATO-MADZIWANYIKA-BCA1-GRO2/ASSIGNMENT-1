
package SeriesProgram;
import java.util.*; //importing scanner and arraylist.

public class SeriesProgram {
 static ArrayList<Series> seriesList = new ArrayList<>(); //creation of arraylist.
   

    public static void main(String[] args) {
        
        menuClass();//menu class method called.
        
    }
    
    public static void updateSeries(){
       Scanner scanner = new Scanner(System.in); //creation of scanner
        System.out.println("PLEASE ENTER A SERIES ID: ");
        String id = scanner.nextLine(); //user inputs ID
        for(Series seriesObject : seriesList){ //if statement to relate object and array.
            if(seriesObject.id.equals(id)){ //for loop to correlate user input with the ID in the database.
               seriesList.remove(seriesObject); // to remove a series from the ArrayList.
                
                System.out.print("Enter a new Series ID: ");
         id = scanner.nextLine(); //user enters new id
        
        System.out.print("Enter New Series Name: ");
        String name = scanner.nextLine(); //user enters new series name
        
        System.out.print("Enter Age Restriction: ");
        int age = scanner.nextInt(); //user  enters new age restriction
        
        System.out.print("Enter Number of Episodes: ");
        int episodes = scanner.nextInt(); //user enters new amount of episodes.
        scanner.nextLine(); 
        

        seriesObject = new Series(id, name, age, episodes); //creation of object to apply all details as one in an arraylist
        seriesList.add(seriesObject); //.add for series to be added to arraylist.
        System.out.println("Series added successfully!");
        
        menuClass(); //back to menu
     
            }
        }
    }
    
    public static void menuClass(){
        Scanner scanner = new Scanner(System.in); //creation of new scanner
        
        //menu options
        System.out.println("1. ADD SERIES \n"
                + "2. DELETE SERIES \n"
                + "3. SEARCH SERIES \n"
                + "4. MODIFY SERIES \n"
                + "5. SERIES REPORT \n"
                + "6. EXIT"
        + "");
        int menuChoice = scanner.nextInt(); //choice for users (they enter a number)
       
       switch(menuChoice){ //case switching for user's menu choice
           case 1: 
               addSeries(); 
               break;
           case 2: deleteSeries();
           break;
           case 3: searchSeries();
           break;
           case 4: updateSeries();
           break;
           case 5: seriesReport();
           break;
           case 6: systemEXIT();
       }
    }
    
    public static void deleteSeries(){
        
        Scanner scanner = new Scanner(System.in); //creation of scanner

        System.out.println("PLEASE ENTER SERIES ID: ");
        String id = scanner.nextLine(); //user enters ID
        for (Series seriesObject : seriesList) { //for loop to relate the object with the arraylist.
            if (seriesObject.id.equals(id)) { //if statement for user input to equal the id in the database.
                System.out.println("DELETING: \n" + seriesObject);
                System.out.println("SUCCESSFULLY DELETED!");
                seriesList.remove(seriesObject); //removal of series as per users request
                System.out.println("HERE'S YOUR CURRENT LIST:\n "+ seriesList); //printing list of series in the database
                menuClass(); //back to menu
                return;//exit loop
                
            }
        }
        System.out.println("Series with ID " + id + " not found.");
        
    }
    public static void systemEXIT(){
        System.exit(0); //shutdown application
    }
    
    public static void addSeries() {
        Scanner scanner = new Scanner(System.in); //create scanner
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine(); //user enters id
        
        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine(); //user enters series name
        
        System.out.print("Enter Age Restriction: ");
        int age = scanner.nextInt(); //user enters age restriction
        
        System.out.print("Enter Number of Episodes: ");
        int episodes = scanner.nextInt(); //user enters no. of episodes
        scanner.nextLine(); //close buffer
        

        Series seriesObject = new Series(id, name, age, episodes); //creation of object
        seriesList.add(seriesObject);//series added with all details in one.
        System.out.println("Series added successfully!");
        
        menuClass(); //back to menu
    }

    public static void searchSeries() {
        Scanner scanner = new Scanner(System.in); //create scanner
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine(); // user enters id to search

        for (Series seriesObject : seriesList) { //for loop to relate object and arraylist
            if (seriesObject.id.equals(id)) {// if statement to check if user input equals to id in database.
                System.out.println("Found: " + seriesObject);
                
                menuClass(); //back to menu
                return; //exit loop
                
                
            }
        }
        System.out.println("Series with ID " + id + " not found."); //if id is not found
        
    }
    
    public static void seriesReport(){
        Scanner scanner = new Scanner(System.in); //creation of scanner

        System.out.println(seriesList); //prints arraylist with the series'
        System.out.println("**PRESS 1 TO GO BACK TO MENU**\n" //options for back to menu or system shutdown
                + "**PRESS 2 TO EXIT APPLICATION**");
        int reportChoice = scanner.nextInt(); //user choice to either shutdown or go back 2 menu.
        switch(reportChoice){ //case switching for user choice
            case 1: menuClass(); //back to menu
            break;
            case 2: System.exit(0); // system shutdown
        }
    }
    
    
}




    

