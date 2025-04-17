package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  
  ArrayList<Operator> OperatorList = new ArrayList<Operator>(); // store all Operators
  ArrayList<Activity> ActivityList = new ArrayList<Activity>(); // store all Activities
  ArrayList<Review> ReviewList = new ArrayList<Review>(); // store all reviews
  
  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}



  /// -------------------------------------------
  /// Search Operators using keyword as a filter.
  /// keyword is a name of a lOCATION, name of OPERATOR, or *.
  /// * will print all created operators.
  /// -------------------------------------------
  public void searchOperators(String keyword) {
    String operatorName; // parameters used to store attributes of Operators
    String operatorEngName, operatorTeReoName, locAbbreviation;
    ArrayList<Operator> MatchingOperators = new ArrayList<Operator>(); 

    // remove trailing spaces in keyword
    keyword = keyword.trim().toLowerCase();

    // if there are no operators made yet 
    if(OperatorList.size() == 0){
      System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are","no","s","."));
      return; // end method
    }
  
    /// -------------------
    /// Print all operators
    /// -------------------
    if(keyword.equals("*") && OperatorList.size() > 0){
      // print initial message 
      System.out.println(Helper.makeOperatorIntroMessage(OperatorList.size()));

      // print all entries
      Helper.printAllOperators(OperatorList);
    }

    /// --------------------
    /// If keyword is not *
    /// --------------------
    else{
      Types.Location location = Helper.setLocation(keyword);// turn keyword into location object

      // iterate through all operator in OperatorList and see if it matches location
      for(Operator operator : OperatorList){
        // retrieve operator's name, location english name, and location te reo name
        operatorEngName = operator.getLocation().getNameEnglish().toLowerCase();
        operatorTeReoName = operator.getLocation().getNameTeReo().toLowerCase();
        locAbbreviation = operator.getLocation().getLocationAbbreviation().toLowerCase();
        operatorName = operator.getName().toLowerCase();

        // if the location match or operatorName/location names contains keyword
        if(operator.getLocation().equals(location) || operatorName.contains(keyword) || operatorEngName.contains(keyword) || operatorTeReoName.contains(keyword) || locAbbreviation.contains(keyword)){
          MatchingOperators.add(operator);
        }
      }  
      
      // introductory message
      System.out.println(Helper.makeOperatorIntroMessage(MatchingOperators.size()));

      // print all entries
      Helper.printAllOperators(MatchingOperators);
    }

  }



  /// -------------------------
  /// Check Operator Validity
  /// - operatorName must be at least 3 characters.
  /// - location must be in the Types.Location enum, 
  /// case insensitive, using Te Reo or English, or abbreviations.
  /// -------------------------
  public void createOperator(String operatorName, String location) {    
    operatorName = operatorName.trim();
    
    // ensure that operatorName is at least 3 characters and not null
    if(operatorName.length() < 3){
      // print message
      System.out.println(MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.getMessage(operatorName));
      return; 
    }
    
    // retrieve enum location from location 
    location = location.trim(); // remove trailing spaces from location
    Types.Location loc = Helper.setLocation(location);

    // ensure that location name is in the Types.Location enum
    if(loc == null){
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
    
    // executes once operator input is proven to be valid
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



  /// ----------------------------------
  /// Show all activities of an operator
  /// ----------------------------------
  public void viewActivities(String operatorId) {
    ArrayList<Activity> activities;
    String name, id, typeName;
    // iterate through all operators if any matches the given id
    for(Operator operator : OperatorList){
      if(operator.getID().equals(operatorId)){
        // show all activities of that operator
        activities = operator.getActivities(); // retrieve array list of activities tied to that operator

        // if there are no activities, stop method and print message
        System.out.println(Helper.makeActivityIntroMessage(activities.size()));

        
        // print out all activities on the operator
        for(Activity activity : activities){
          // attributes of an activity
          name = activity.getName();
          id = activity.getID();
          typeName = activity.getType().toString();
          
          // print formatted message
          System.out.println(MessageCli.ACTIVITY_ENTRY.getMessage(name, id, typeName, operator.getName()));
        }
        
        return;
      }
    }

    // no operators found
    System.out.println(MessageCli.OPERATOR_NOT_FOUND.getMessage(operatorId));
  }



  public void createActivity(String activityName, String activityType, String operatorId) {
    // remove trailing spaces
    activityName = activityName.trim(); 
    operatorId = operatorId.trim();

    // check if length of activityName is 3 or more
    if(activityName.length() < 3){
      System.out.println(MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.getMessage(activityName));
      return;
    }
    
    // -----------------
    // Activity Creation
    // -----------------

    // search operator with matching ID
    int size; Activity newActivity; String typeName;
    for(Operator operator : OperatorList){
      // if the current operator's Id and the operatorId parameter matches
      if(operator.getID().equals(operatorId)){
        operator.addActivity(activityName, Types.ActivityType.fromString(activityType));
        
        // get that created activity from operator
        size = operator.getActivities().size();
        newActivity = operator.getActivities().get(size - 1); // get the last element of the operator's activities
        typeName = newActivity.getType().getName();

        // add newActivity to ActivityList
        ActivityList.add(newActivity);

        // print message
        System.out.println(MessageCli.ACTIVITY_CREATED.getMessage(activityName, newActivity.getID(), typeName, operator.getName()));

        // stop method
        return;
      }
    }

    // if no matching operator id is found, print message
    System.out.println(MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.getMessage(operatorId));

  }

  
  
  /// -------------------------------------------
  /// Search all Activities using keyword as a filter.
  /// keyword is a name of LOCATION, TYPE of activity, NAME of activity, or *.
  /// * will print all created activities. Does not ignore macrons.
  /// -------------------------------------------
  public void searchActivities(String keyword) {
    String name, type, operatorEngName, operatorTeReoName, locAbbreviation;
    Operator operator;
    ArrayList<Activity> matchingActivities = new ArrayList<Activity>();

    // case insensitive, ignore trailing spaces, does not ignore accents
    keyword = keyword.trim().toLowerCase();

    // if no activities have been created yet
    if(ActivityList.size() == 0){
      System.out.println(MessageCli.ACTIVITIES_FOUND.getMessage("are","no","ies","."));
      return; // immediately end method
    }
    
    /// --------------------
    /// print all activities
    /// --------------------
    if(keyword.equals("*")){
      // print intro message
      System.out.println(Helper.makeActivityIntroMessage(ActivityList.size()));

      // print all entries
      Helper.printAllActivities(ActivityList, OperatorList);
    }

    /// -------------------
    /// if keyword is not *
    /// -------------------
    else{
      // check amount of activities match
      for(Activity activity : ActivityList){
        // all activity properties
        name = activity.getName().toLowerCase();
        type = activity.getType().toString().toLowerCase();
        
        // get english, te reo, and abbreviation of the operator's location
        operator = Helper.retrieveActivitiesOperator(activity.getID(), OperatorList);
        operatorEngName = operator.getLocation().getNameEnglish().toLowerCase();
        operatorTeReoName = operator.getLocation().getNameTeReo().toLowerCase();
        locAbbreviation = operator.getLocation().getLocationAbbreviation().toLowerCase();

        // if keyword is present, add activity to matchingActivities
        if(name.contains(keyword) || type.contains(keyword) || operatorEngName.contains(keyword) || operatorTeReoName.contains(keyword) || locAbbreviation.contains(keyword)){
          matchingActivities.add(activity);
        }
        
      }
      
      // print intro message 
      System.out.println(Helper.makeActivityIntroMessage(matchingActivities.size()));

      // print all activities in matchingActivity
      Helper.printAllActivities(matchingActivities, OperatorList);
    }
  }

  /// --------------------------------------------------------------------
  /// REVIEWS are made by users on activities of an operator. They include:
  /// Reviewer's name, rating, comment, review type.
  /// A review's ID is the activity's ID with an added -R<NUM> at the end.
  /// ---------------------------------------------------------------------


  /// --------------------------------------------------------------
  /// PUBLIC REVIEW are visible to everyone, the reviewer's name can
  /// be kept anonymous. Can be ENDORSED by administrators.
  /// --------------------------------------------------------------
  public void addPublicReview(String activityId, String[] options) {
    /// options array include:
    /// [0] = name, [1] = anonimity, [2] = rating,  [3] = comment
    Activity matchingActivity = Helper.findMatchingActivity(activityId, ActivityList);
    int reviewId;
    String actId; // proper activity id with correct case, in case activityId parameter has incorrect case
    
    // if invalid ID
    if(matchingActivity == null){
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // amount of reviews in the matching activity + 1 is the ID for the review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    PublicReview newReview = new PublicReview(options[0], options[2], options[3], actId, reviewId, options[1]);

    // add review to ReviewList and activity
    ReviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print message
    System.out.println(MessageCli.REVIEW_ADDED.getMessage("Public", newReview.getID(), matchingActivity.getName()));
  }




  /// ------------------------------------------------
  /// PRIVATE REVIEWS are only visible to the opertor
  /// Includes reviewer's EMAIL and FOLLOW-UP request.
  /// ------------------------------------------------
  public void addPrivateReview(String activityId, String[] options) {
    /// options array include:
    /// [0] = name, [1] = email, [2] = rating,  [3] = comment, [4] = follow-up request
    Activity matchingActivity = Helper.findMatchingActivity(activityId, ActivityList);
    int reviewId;
    String actId;

    // if invalid ID
    if(matchingActivity == null){
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }
    
    // add review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    PrivateReview newReview = new PrivateReview(options[0], options[2], options[3], actId, reviewId, options[1], options[4]);

    // add review to ReviewList and activity
    ReviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print out message 
    System.out.println(MessageCli.REVIEW_ADDED.getMessage("Private", newReview.getID(), matchingActivity.getName()));
  }



  public void addExpertReview(String activityId, String[] options) {
    /// options array include:
    /// [0] = name, [1] = rating, [2] = comment,  [3] = recommend
    Activity matchingActivity = Helper.findMatchingActivity(activityId, ActivityList);
    int reviewId;
    String actId;

    // if invalid ID
    if(matchingActivity == null){
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }
    
    // add review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    ExpertReview newReview = new ExpertReview(options[0], options[1], options[2], actId, reviewId, options[3]);

    // add review to ReviewList and activity
    ReviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print out message 
    System.out.println(MessageCli.REVIEW_ADDED.getMessage("Expert", newReview.getID(), matchingActivity.getName()));
  }



  /// ---------------------------------------------
  /// Displays ALL reviews for a specified activity
  /// Public, private, expert review included.
  /// ---------------------------------------------
  public void displayReviews(String activityId) {
    Activity matchingActivity = null;
    ArrayList<Review> reviews;
    // check for valid activity id
    for(Activity activity : ActivityList){
      if(activity.getID().equalsIgnoreCase(activityId)){
        matchingActivity = activity;
      }
    }

    // if no valid activity found
    if(matchingActivity == null){
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // create intro message
    reviews = matchingActivity.getReviews();
    System.out.println(Helper.makeReviewIntroMessage(reviews.size(), matchingActivity.getName()));

    // print all reviews
    Helper.printAllReviews(reviews);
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
