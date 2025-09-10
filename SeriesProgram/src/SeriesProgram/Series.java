
package SeriesProgram;
import java.util.*; //scanner import

class Series{
    
    //creation of variables
public String id;
    public String name;
    public int ageRestriction;
    public int episodes;

    public Series(String id, String name, int ageRestriction, int episodes) { //create constructor
        this.id = id;
        this.name = name;
        this.ageRestriction = ageRestriction;
        this.episodes = episodes;
    }

    public String toString() { // toString method to print variables when needed
        return "ID: " + id + ", Name: " + name + 
               ", Age Restriction: " + ageRestriction + 
               ", Episodes: " + episodes;
    }
} 
