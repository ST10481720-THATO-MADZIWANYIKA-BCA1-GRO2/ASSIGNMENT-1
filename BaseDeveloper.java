
package employeedatabase;


public class BaseDeveloper {
    private int monthlySalary = 35000;
    private int dailyWorkHours = 6;
    private String branch = "CapeTown";
    private String nameSurname;
    private String idNumber;
    
    public String getnameSurname(){
        return nameSurname;
    }
    public String getidNumber(){
        return idNumber;
    }
    
    
    public int getmonthlySalary(){
        return monthlySalary;
    }
    
    public int getdailyWorkHours(){
        return dailyWorkHours;
    }
    
    public String getbranch(){
        return branch;
    }
    
    public void setnameSurname(String nameSurname){
        this.nameSurname = nameSurname;
    }
    
    public void setidNumber(String idNumber){
        this.idNumber = idNumber;
    }
}
