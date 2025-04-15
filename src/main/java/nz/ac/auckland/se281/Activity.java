package nz.ac.auckland.se281;

public class Activity {

  // private fields
  private String name;
  private Types.ActivityType type;
  private String id;
  
  public Activity(String name, Types.ActivityType type, int idNum, String operatorID){
    this.name = name;
    this.type = type;

    // get activity id and pad with zeroes if necessary
    id = operatorID + "-" + Helper.ThreeDigit(idNum);
  }

  public String getName(){
    return name;
  }

  public Types.ActivityType getType(){
    return type;
  }

  public String getID(){
    return id;
  }



}
