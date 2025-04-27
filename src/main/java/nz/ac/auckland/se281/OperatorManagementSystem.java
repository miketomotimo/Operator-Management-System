package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Collections;

public class OperatorManagementSystem {

  ArrayList<Operator> operatorList = new ArrayList<Operator>(); // store all Operators
  ArrayList<Activity> activityList = new ArrayList<Activity>(); // store all Activities
  ArrayList<Review> reviewList = new ArrayList<Review>(); // store all reviews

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
    if (operatorList.size() == 0) {
      System.out.println(MessageCli.OPERATORS_FOUND.getMessage("are", "no", "s", "."));
      return; // end method
    }

    /// -------------------
    /// Print all operators
    /// -------------------
    if (keyword.equals("*") && operatorList.size() > 0) {
      // print initial message
      System.out.println(Helper.makeOperatorIntroMessage(operatorList.size()));

      // print all entries
      Helper.printAllOperators(operatorList);
    }

    /// --------------------
    /// If keyword is not *
    /// --------------------
    else {
      // turn keyword into location object
      Types.Location location = Types.Location.fromString(keyword);

      // iterate through all operator in operatorList and see if it matches location
      for (Operator operator : operatorList) {
        // retrieve operator's name, location english name, and location te reo name
        operatorEngName = operator.getLocation().getNameEnglish().toLowerCase();
        operatorTeReoName = operator.getLocation().getNameTeReo().toLowerCase();
        locAbbreviation = operator.getLocation().getLocationAbbreviation().toLowerCase();
        operatorName = operator.getName().toLowerCase();

        // if the location match or operatorName/location names contains keyword
        if (operator.getLocation().equals(location)
            || operatorName.contains(keyword)
            || operatorEngName.contains(keyword)
            || operatorTeReoName.contains(keyword)
            || locAbbreviation.contains(keyword)) {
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
    if (operatorName.length() < 3) {
      // print message
      System.out.println(
          MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.getMessage(operatorName));
      return;
    }

    
    location = location.trim(); // remove trailing spaces from location
    Types.Location loc = Types.Location.fromString(location); // retrieve enum location from location

    // ensure that location name is in the Types.Location enum
    if (loc == null) {
      System.out.println(MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.getMessage(location));
      return;
    }

    // detect if operator with same name and location already exists in operatorList
    String locname;
    // iterate through each element in operator
    for (Operator operator : operatorList) {
      if (operator.getName().equals(operatorName) && operator.getLocation().equals(loc)) {

        // format locname with loc format then print message
        locname =
            Helper.locFormat(
                operator.getLocation().getNameEnglish(), operator.getLocation().getNameTeReo());
        System.out.println(
            MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.getMessage(
                operator.getName(), locname));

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
    if (operatorList.size() > 0) {
      for (Operator instance : operatorList) {
        if (instance.getLocation().equals(loc)) {
          id++;
        }
      }
    }

    // Create Operator
    Operator createdOperator = new Operator(operatorName, loc, id);
    operatorList.add(createdOperator);
  }

  /// ----------------------------------
  /// Show all activities of an operator
  /// ----------------------------------
  public void viewActivities(String operatorId) {
    ArrayList<Activity> activities;
    String name, id, typeName;
    // iterate through all operators if any matches the given id
    for (Operator operator : operatorList) {
      if (operator.getID().equals(operatorId)) {
        // show all activities of that operator
        activities =
            operator.getActivities(); // retrieve array list of activities tied to that operator

        // if there are no activities, stop method and print message
        System.out.println(Helper.makeActivityIntroMessage(activities.size()));

        // print out all activities on the operator
        for (Activity activity : activities) {
          // attributes of an activity
          name = activity.getName();
          id = activity.getID();
          typeName = activity.getType().toString();

          // print formatted message
          System.out.println(
              MessageCli.ACTIVITY_ENTRY.getMessage(name, id, typeName, operator.getName()));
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
    if (activityName.length() < 3) {
      System.out.println(
          MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.getMessage(activityName));
      return;
    }

    // -----------------
    // Activity Creation
    // -----------------

    // search operator with matching ID
    int size;
    Activity newActivity;
    String typeName;
    for (Operator operator : operatorList) {
      // if the current operator's Id and the operatorId parameter matches
      if (operator.getID().equals(operatorId)) {
        operator.addActivity(activityName, Types.ActivityType.fromString(activityType));

        // get that created activity from operator
        size = operator.getActivities().size();
        newActivity =
            operator
                .getActivities()
                .get(size - 1); // get the last element of the operator's activities
        typeName = newActivity.getType().getName();

        // add newActivity to activityList
        activityList.add(newActivity);

        // print message
        System.out.println(
            MessageCli.ACTIVITY_CREATED.getMessage(
                activityName, newActivity.getID(), typeName, operator.getName()));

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
    if (activityList.size() == 0) {
      System.out.println(MessageCli.ACTIVITIES_FOUND.getMessage("are", "no", "ies", "."));
      return; // immediately end method
    }

    /// --------------------
    /// print all activities
    /// --------------------
    if (keyword.equals("*")) {
      // print intro message
      System.out.println(Helper.makeActivityIntroMessage(activityList.size()));

      // print all entries
      Helper.printAllActivities(activityList, operatorList);
    }

    /// -------------------
    /// if keyword is not *
    /// -------------------
    else {
      // check amount of activities match
      for (Activity activity : activityList) {
        // all activity properties
        name = activity.getName().toLowerCase();
        type = activity.getType().toString().toLowerCase();

        // get english, te reo, and abbreviation of the operator's location
        operator = Helper.retrieveActivitiesOperator(activity.getID(), operatorList);
        operatorEngName = operator.getLocation().getNameEnglish().toLowerCase();
        operatorTeReoName = operator.getLocation().getNameTeReo().toLowerCase();
        locAbbreviation = operator.getLocation().getLocationAbbreviation().toLowerCase();

        // if keyword is present, add activity to matchingActivities
        if (name.contains(keyword)
            || type.contains(keyword)
            || operatorEngName.contains(keyword)
            || operatorTeReoName.contains(keyword)
            || locAbbreviation.contains(keyword)) {
          matchingActivities.add(activity);
        }
      }

      // print intro message
      System.out.println(Helper.makeActivityIntroMessage(matchingActivities.size()));

      // print all activities in matchingActivity
      Helper.printAllActivities(matchingActivities, operatorList);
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
    Activity matchingActivity = Helper.findMatchingActivity(activityId, activityList);
    int reviewId;
    String
        actId; // proper activity id with correct case, in case activityId parameter has incorrect
               // case

    // if invalid ID
    if (matchingActivity == null) {
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // amount of reviews in the matching activity + 1 is the ID for the review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    options[2] =
        Integer.toString(
            Helper.ratingLimits(Integer.parseInt(options[2]))); // make sure limit is between 1-5
    PublicReview newReview =
        new PublicReview(options[0], options[2], options[3], actId, reviewId, options[1]);

    // add review to reviewList and activity
    reviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print message
    System.out.println(
        MessageCli.REVIEW_ADDED.getMessage(
            "Public", newReview.getID(), matchingActivity.getName()));
  }

  /// ------------------------------------------------
  /// PRIVATE REVIEWS are only visible to the opertor
  /// Includes reviewer's EMAIL and FOLLOW-UP request.
  /// ------------------------------------------------
  public void addPrivateReview(String activityId, String[] options) {
    /// options array include:
    /// [0] = name, [1] = email, [2] = rating,  [3] = comment, [4] = follow-up request
    Activity matchingActivity = Helper.findMatchingActivity(activityId, activityList);
    int reviewId;
    String actId;

    // if invalid ID
    if (matchingActivity == null) {
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // add review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    options[2] =
        Integer.toString(
            Helper.ratingLimits(Integer.parseInt(options[2]))); // make sure limit is between 1-5
    PrivateReview newReview =
        new PrivateReview(
            options[0], options[2], options[3], actId, reviewId, options[1], options[4]);

    // add review to reviewList and activity
    reviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print out message
    System.out.println(
        MessageCli.REVIEW_ADDED.getMessage(
            "Private", newReview.getID(), matchingActivity.getName()));
  }

  /// ---------------------------------------
  /// EXPERT REVIEWS are visible to everyone.
  /// An expert can recommend an activity.
  /// ---------------------------------------
  public void addExpertReview(String activityId, String[] options) {
    /// options array include:
    /// [0] = name, [1] = rating, [2] = comment,  [3] = recommend
    Activity matchingActivity = Helper.findMatchingActivity(activityId, activityList);
    int reviewId;
    String actId;

    // if invalid ID
    if (matchingActivity == null) {
      // print message
      System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // add review
    reviewId = matchingActivity.getReviews().size() + 1;
    actId = matchingActivity.getID();
    options[1] =
        Integer.toString(
            Helper.ratingLimits(Integer.parseInt(options[1]))); // make sure limit is between 1-5
    ExpertReview newReview =
        new ExpertReview(options[0], options[1], options[2], actId, reviewId, options[3]);

    // add review to reviewList and activity
    reviewList.add(newReview);
    matchingActivity.addReview(newReview);

    // print out message
    System.out.println(
        MessageCli.REVIEW_ADDED.getMessage(
            "Expert", newReview.getID(), matchingActivity.getName()));
  }

  /// ---------------------------------------------
  /// Displays ALL reviews for a specified activity
  /// Public, private, expert review included.
  /// ---------------------------------------------
  public void displayReviews(String activityId) {
    Activity matchingActivity = Helper.findMatchingActivity(activityId, activityList);
    ArrayList<Review> reviews;

    // if no valid activity found
    if (matchingActivity == null) {
      System.out.println(MessageCli.ACTIVITY_NOT_FOUND.getMessage(activityId));
      // System.out.println(MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.getMessage(activityId));
      return;
    }

    // create intro message
    reviews = matchingActivity.getReviews();
    System.out.println(Helper.makeReviewIntroMessage(reviews.size(), matchingActivity.getName()));

    // print all reviews
    Helper.printAllReviews(reviews);
  }

  /// ----------------------------------------------------------
  /// Admins can endorse PUBLIC reviews only
  /// An endorsed review will give an extra message when printed
  /// ----------------------------------------------------------
  public void endorseReview(String reviewId) {
    PublicReview publicReview;
    // find review through Id
    Review matchingReview = Helper.findMatchingReview(reviewId, reviewList);

    // check if reviewId is valid
    if (matchingReview == null) {
      System.out.println(MessageCli.REVIEW_NOT_FOUND.getMessage(reviewId));
      return;
    }

    // check if review is a public review
    if (!(matchingReview instanceof PublicReview)) {
      System.out.println(MessageCli.REVIEW_NOT_ENDORSED.getMessage(reviewId));
      return;
    }

    // add endorsement to public review
    publicReview = (PublicReview) matchingReview; // cast to PublicReview
    publicReview.addEndorsement();
    System.out.println(MessageCli.REVIEW_ENDORSED.getMessage(reviewId)); // print message
  }

  /// -------------------------------------------------------------------
  /// Activity admins can resolve a PRIVATE review
  /// Once resolved, the admins message is printed underneath the review.
  /// -------------------------------------------------------------------
  public void resolveReview(String reviewId, String response) {
    PrivateReview privateReview;
    // find review through Id
    Review matchingReview = Helper.findMatchingReview(reviewId, reviewList);

    // check if reviewId is valid
    if (matchingReview == null) {
      System.out.println(MessageCli.REVIEW_NOT_FOUND.getMessage(reviewId));
      return;
    }

    // check if review is a private review
    if (!(matchingReview instanceof PrivateReview)) {
      System.out.println(MessageCli.REVIEW_NOT_RESOLVED.getMessage(reviewId));
      return;
    }

    // resolve private review
    privateReview = (PrivateReview) matchingReview;
    privateReview.resolve(response);
    System.out.println(MessageCli.REVIEW_RESOLVED.getMessage(privateReview.getID()));
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    ExpertReview expertReview;
    // find review through Id
    Review matchingReview = Helper.findMatchingReview(reviewId, reviewList);

    // check if reviewId is valid
    if (matchingReview == null) {
      System.out.println(MessageCli.REVIEW_NOT_FOUND.getMessage(reviewId));
      return;
    }

    // check if review is a private review
    if (!(matchingReview instanceof ExpertReview)) {
      System.out.println(MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.getMessage(reviewId));
      return;
    }

    // add image to expert review
    expertReview = (ExpertReview) matchingReview;
    expertReview.addImage(imageName);
    System.out.println(MessageCli.REVIEW_IMAGE_ADDED.getMessage(imageName, reviewId));
  }

  /// ----------------------------------------------------
  /// Display the highest RATED ACTIVITY based on LOCATION
  /// The ratings of each location are averaged.
  /// Only take into account PUBLIC and EXPERT reviews.
  /// ----------------------------------------------------
  public void displayTopActivities() {
    /// -----------------------------------------------------------------------------
    /// Stores the top reviewed activity of each location
    /// create an array list that stores the top activities based on location:
    /// [0] = Auckland, [1] = Hamilton, [2] = Tauranga, [3] = Taupo, [4] = Wellington
    /// [5] = Nelson, [6] = Christchurch, [7] = Dunedin
    /// ------------------------------------------------------------------------------
    ArrayList<Activity> topActivities = new ArrayList<Activity>(Collections.nCopies(8, null));
    // other variables
    Operator operator;
    Types.Location location;
    int i = 0; // iterator used to index topActivities arrayList
    String engName, teReoName, locFormat, activityName, averagedRating;

    // for loop over all activities
    for (Activity activity : activityList) {
      // through activity's ID, we obtain the operator tied to it
      operator = Helper.retrieveActivitiesOperator(activity.getID(), operatorList);

      // through the operator, we obtain the location object
      location = operator.getLocation();

      // compare with previously iterated activities in that location
      switch (location) {
        case Types.Location.AKL ->
            topActivities.set(0, Helper.compareAvgRatings(topActivities.get(0), activity));
        case Types.Location.HLZ ->
            topActivities.set(1, Helper.compareAvgRatings(topActivities.get(1), activity));
        case Types.Location.TRG ->
            topActivities.set(2, Helper.compareAvgRatings(topActivities.get(2), activity));
        case Types.Location.TUO ->
            topActivities.set(3, Helper.compareAvgRatings(topActivities.get(3), activity));
        case Types.Location.WLG ->
            topActivities.set(4, Helper.compareAvgRatings(topActivities.get(4), activity));
        case Types.Location.NSN ->
            topActivities.set(5, Helper.compareAvgRatings(topActivities.get(5), activity));
        case Types.Location.CHC ->
            topActivities.set(6, Helper.compareAvgRatings(topActivities.get(6), activity));
        case Types.Location.DUD ->
            topActivities.set(7, Helper.compareAvgRatings(topActivities.get(7), activity));
      }
    }
    // iterate through all locations enum

    for (Types.Location loc : Types.Location.values()) {
      // get location format
      engName = loc.getNameEnglish();
      teReoName = loc.getNameTeReo();
      locFormat = Helper.locFormat(engName, teReoName);

      // if no activities in a location has any reviews (AKA index in topActivities is 0
      if (topActivities.get(i).averageRating() == 0) {
        System.out.println(MessageCli.NO_REVIEWED_ACTIVITIES.getMessage(locFormat)); // print message
        i++;
        continue; // skip to the next loop iteration
      }
      
      // if there is a top ranked activity
      activityName = topActivities.get(i).getName(); // get name of activity
      averagedRating =
          Integer.toString(
              topActivities.get(i).averageRating()); // get avg rating and convert to string
      System.out.println(
          MessageCli.TOP_ACTIVITY.getMessage(locFormat, activityName, averagedRating));

      i++; // increment iterator
    }
  }
}
