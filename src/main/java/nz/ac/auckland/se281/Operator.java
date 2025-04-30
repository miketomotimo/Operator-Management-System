package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Operator {

  // instance attributes
  private String name;
  private Types.Location location;
  private String id;
  private ArrayList<Activity> activityList = new ArrayList<Activity>();

  public Operator(String operatorName, Types.Location location, int idNum) {
    this.name = operatorName;
    this.location = location;

    // assign operator ID
    this.id = Helper.getInitials(operatorName) + "-" + this.location.getLocationAbbreviation() + "-"
        + Helper.ThreeDigit(idNum);

    // message when operator is created successfully
    String engName = this.location.getNameEnglish();
    String tereoName = this.location.getNameTeReo();
    String locFormat = Helper.locFormat(engName, tereoName); // in case of engName and tereoName are identical

    System.out.println(MessageCli.OPERATOR_CREATED.getMessage(name, id, locFormat));
  }

  public String getName() {
    return name;
  }

  public Types.Location getLocation() {
    return location;
  }

  public String getID() {
    return id;
  }

  // add an activity to an operator
  public void addActivity(String name, Types.ActivityType type) {
    // get amount of activities tied to an operator and add by 1, as the id starts
    // at 1
    int idNum = this.activityList.size() + 1;
    Activity newActivity = new Activity(name, type, idNum, id);
    activityList.add(newActivity);
  }

  public ArrayList<Activity> getActivities() {
    return activityList;
  }

}
