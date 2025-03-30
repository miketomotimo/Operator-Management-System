package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  // store all instances across method calls
  ArrayList<Operator> OperatorList = new ArrayList<Operator>();
  
  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // use message.cli file to format printed message
    //System.out.println("There are no matching operators found.");
    System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are","no","s","."));
   // 0 operators
  }

  public void createOperator(String operatorName, String location) {    
    
    // retrieve enum location from location string
    Types.Location loc = Helper.setLocation(location);
    int id = 1; // ID number of created operator
    
    // get amount of previous operators established in the same location
    if(OperatorList.size() > 0){
      for(Operator instance: OperatorList){
        if(instance.getLocation().equals(loc)){
          id++;
        }
      }
    }
    
    
    // Create Operator
    Operator createdOperator = new Operator(operatorName, loc, id);
    OperatorList.add(createdOperator);  


  }










  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
