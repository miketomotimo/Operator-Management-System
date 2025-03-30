package nz.ac.auckland.se281;


public class Operator {

  // instance attributes
  private String name;
  private Types.Location location;
  private 

  
  public Operator(String operatorName, String location){
    this.name = operatorName;
    
    // assign location enum from Types.java to location attribute
    if(location.equals("AKL")){ 
      this.location = Types.Location.AKL; 
      System.out.println("YAY!");
    }
    else if(location.equals("HLZ")){ this.location = Types.Location.HLZ; }
    else if(location.equals("TRG")){ this.location = Types.Location.TRG; }
    else if(location.equals("TUO")){ this.location = Types.Location.TUO; }
    else if(location.equals("WLG")){ this.location = Types.Location.WLG; }
    else if(location.equals("NSN")){ this.location = Types.Location.NSN; }
    else if(location.equals("CHC")){ this.location = Types.Location.CHC; }
    else if(location.equals("DUD")){ this.location = Types.Location.DUD; }
    
    // assign operator ID
    
  }

  public void OperatorSuccess(){
    String engName = this.location.getNameEnglish();
    String tereoName = this.location.getNameTeReo();
    System.out.println("Successfully created operator '" + this.name + "' located in '" + engName + " | " + tereoName + "'.");
  }



}
