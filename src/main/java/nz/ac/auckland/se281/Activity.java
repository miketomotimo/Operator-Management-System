package nz.ac.auckland.se281;

public class Activity {

  private String name;
  private Types.ActivityType type;
  
  public Activity(String name, Types.ActivityType type){
    this.name = name;
    this.type = type;
  }

  public String getName(){
    return name;
  }

  public Types.ActivityType getType(){
    return type;
  }



}
