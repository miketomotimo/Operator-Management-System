package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  // store all instances across method calls
  ArrayList<Operator> OperatorList = new ArrayList<Operator>();
  
  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}



  public void searchOperators(String keyword) {
    String operatorName, locName, ID;

    // use message.cli file to format printed message
    if(keyword.equals("*") && OperatorList.size() > 0){
      
      // print initial message 
      if(OperatorList.size() > 1){
        System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are", Integer.toString(OperatorList.size()), "s", ":"));
      }
      else{ // in case of only 1 operator found
        System.out.println(MessageCli.OPERATORS_FOUND.getMessage("is","1", "", ":"));
      }

      // print all entries
      for(Operator operator : OperatorList){
        // get relevant attributes of operator
        operatorName = operator.getName();
        ID = operator.getID();
        locName = Helper.locFormat(operator.getLocation().getNameEnglish(), operator.getLocation().getNameTeReo());
        
        // print message with template
        System.out.println(MessageCli.OPERATOR_ENTRY.getMessage(operatorName, ID, locName));
      }
    }
    else{
      // named operator
      // turn keyword into location object
      Types.Location location = Helper.setLocation(keyword);
      int matches = 0;

      // iterate through all operator in OperatorList and see if it matches location
      for(Operator operator : OperatorList){
        if(operator.getLocation().equals(location)){
          matches++;
        }
      }  
      
      // introductory message
      if(matches > 1){
        System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are", Integer.toString(matches), "s", ":"));
      }
      else if(matches == 1){ // in case of only 1 operator found
        System.out.println(MessageCli.OPERATORS_FOUND.getMessage("is","1", "", ":"));
      }
      else{ System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are","no","s",".")); }

      // print all entries
      if(matches > 0){
        
        for(Operator operator : OperatorList){
          if(operator.getLocation().equals(location)){
            operatorName = operator.getName();
            ID = operator.getID();
            locName = Helper.locFormat(operator.getLocation().getNameEnglish(), operator.getLocation().getNameTeReo());
            
            System.out.println(MessageCli.OPERATOR_ENTRY.getMessage(operatorName, ID, locName));
          }
        }
      }

    }
  }




  public void createOperator(String operatorName, String location) {    
    
    /// -------------------------
    /// Check Operator Validity
    /// - operatorName must be at least 3 characters.
    /// - location must be in the Types.Location enum, case insensitive, using Te Reo or English, or abbreviations.
    /// -------------------------
    
    // ensure that operatorName is at least 3 characters and not null
    if(operatorName.length() < 3){
      // print message
      System.out.println(MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.getMessage(operatorName));
      return; // return null
    }
    else if(operatorName.equals(null)){
      // print message
      System.out.println(MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.getMessage("null"));
      return; // return null
    }

    
    // retrieve enum location from location string
    Types.Location loc = Helper.setLocation(location);

    // ensure that location name is in the Types.Location enum
    if(loc.equals(null)){
      System.out.println(MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.getMessage(location));
      return;
    }


    // detect if operator with same name and location already exists in OperatorList
    String locname; 
    // iterate through each element in operator
    for(Operator operator : OperatorList){
      if(operator.getName().equals(operatorName) && operator.getLocation().equals(loc)){
        
        // format locname with loc format then print message 
        locname = Helper.locFormat(operator.getLocation().getNameEnglish(), operator.getLocation().getNameTeReo());
        System.out.println(MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.getMessage(operator.getName(), locname));
        
        // end method immediately afterwards
        return; 
      }
    }


    /// ------------------------
    /// Operator Creation
    /// ------------------------
    /// executes once operator input is proven to be valid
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
