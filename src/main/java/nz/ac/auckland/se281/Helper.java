package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Helper {

  public Helper() {
  }

  // get initials method
  public static String getInitials(String operatorName) {
    // split operatorName by spaces
    String[] words = operatorName.split("\\s+");
    String initials = "";

    for (String element : words) {
      // add the first character from each element and add it to initials string
      initials += element.charAt(0);
    }

    // capitalise string and return
    return initials.toUpperCase();
  }

  // pad number zeroes until it is 3 digits long
  public static String ThreeDigit(int num) {
    return String.format("%03d", num);
  }

  // loc format
  public static String locFormat(String eng, String teReo) {

    if (eng.equals(teReo)) {
      return eng;
    } else {
      return eng + " | " + teReo;
    }
  }

  public static String makeOperatorIntroMessage(int amount) {
    // amount is either OperatorList.size(), or matchingOperators.size()
    String introMessage;

    // introductory message
    if (amount > 1) {
      introMessage = MessageCli.OPERATORS_FOUND.getMessage("are", Integer.toString(amount), "s", ":");
    } else if (amount == 1) { // in case of only 1 operator found
      introMessage = MessageCli.OPERATORS_FOUND.getMessage("is", "1", "", ":");
    } else {
      introMessage = MessageCli.OPERATORS_FOUND.getMessage("are", "no", "s", ".");
    }

    return introMessage;
  }

  public static String makeActivityIntroMessage(int amount) {
    // amount is either ActivityList.size(), or matchingActivities.size()
    String introMessage;

    // introductory message
    if (amount > 1) {
      introMessage = MessageCli.ACTIVITIES_FOUND.getMessage("are", Integer.toString(amount), "ies", ":");
    } else if (amount == 1) { // in case of only 1 activity found
      introMessage = MessageCli.ACTIVITIES_FOUND.getMessage("is", "1", "y", ":");
    } else {
      introMessage = MessageCli.ACTIVITIES_FOUND.getMessage("are", "no", "ies", ".");
    }

    return introMessage;
  }

  public static String makeReviewIntroMessage(int amount, String activityId) {
    // amount is ReviewList.size()
    String introMessage;

    // introductory message
    if (amount > 1) {
      introMessage = MessageCli.REVIEWS_FOUND.getMessage("are", Integer.toString(amount), "s", activityId);
    } else if (amount == 1) { // in case of only 1 review found
      introMessage = MessageCli.REVIEWS_FOUND.getMessage("is", "1", "", activityId);
    } else {
      introMessage = MessageCli.REVIEWS_FOUND.getMessage("are", "no", "s", activityId);
    }

    return introMessage;
  }

  public static Operator retrieveActivitiesOperator(String activityId, ArrayList<Operator> operatorList) {
    String operatorId;
    // iterate through all operators that matches the id
    for (Operator operator : operatorList) {
      // retrieve operator's ID
      operatorId = operator.getID();

      if (activityId.contains(operatorId)) {
        return operator;
      }
    }

    return null;
  }

  public static Activity findMatchingActivity(String activityId, ArrayList<Activity> activityList) {

    // find activity through activityId
    for (Activity activity : activityList) {
      if (activity.getID().equalsIgnoreCase(activityId)) {
        return activity;
      }
    }

    // no activities match the activityId
    return null;
  }

  public static Review findMatchingReview(String reviewId, ArrayList<Review> reviewList) {

    // find review through reviewId
    for (Review review : reviewList) {
      if (review.getID().equalsIgnoreCase(reviewId)) {
        return review;
      }
    }

    // no reviews match the reviewId
    return null;
  }

  public static void printAllActivities(ArrayList<Activity> activityList, ArrayList<Operator> operatorList) {
    String name, type, id, operatorName;
    for (Activity activity : activityList) {
      // all activity properties
      name = activity.getName();
      type = activity.getType().toString();
      id = activity.getID();
      // retrieve operator name tied to the activity
      operatorName = Helper.retrieveActivitiesOperator(id, operatorList).getName();

      // print message
      System.out.println(MessageCli.ACTIVITY_ENTRY.getMessage(name, id, type, operatorName));
    }
  }

  public static void printAllOperators(ArrayList<Operator> operatorList) {
    String operatorName, ID, locName;
    for (Operator operator : operatorList) {
      // get relevant attributes of operator
      operatorName = operator.getName();
      ID = operator.getID();
      locName = Helper.locFormat(operator.getLocation().getNameEnglish(), operator.getLocation().getNameTeReo());

      // print message with template
      System.out.println(MessageCli.OPERATOR_ENTRY.getMessage(operatorName, ID, locName));
    }
  }

  public static void printAllReviews(ArrayList<Review> reviewList) {
    String ReviewerName, ID, comment, rating, images;
    PublicReview publicReview;
    PrivateReview privateReview;
    ExpertReview expertReview;
    for (Review review : reviewList) {
      // get relevant attributes of review
      ReviewerName = review.getName();
      rating = review.getRating();
      ID = review.getID();
      comment = review.getComment();

      /// --------------------
      /// print public review
      /// --------------------
      if (review instanceof PublicReview) {
        publicReview = (PublicReview) review; // cast review to type PublicReview

        // print entry header
        if (publicReview.getAnonimity().equals("y")) {
          System.out.println(MessageCli.REVIEW_ENTRY_HEADER.getMessage(rating, "5", "Public", ID, "Anonymous"));
        } else {
          // print name if anonymous is 'n'
          System.out.println(MessageCli.REVIEW_ENTRY_HEADER.getMessage(rating, "5", "Public", ID, ReviewerName));
        }

        // print comment with format
        System.out.println(MessageCli.REVIEW_ENTRY_REVIEW_TEXT.getMessage(comment));

        // print endorsement message
        if (publicReview.getEndorsement().equals("y")) {
          System.out.println(MessageCli.REVIEW_ENTRY_ENDORSED.getMessage());
        }
      }

      /// --------------------
      /// print private review
      /// --------------------
      else if (review instanceof PrivateReview) {
        privateReview = (PrivateReview) review; // cast review to type PrivateReview

        // print entry header
        System.out.println(MessageCli.REVIEW_ENTRY_HEADER.getMessage(rating, "5", "Private", ID, ReviewerName));
        // print comment with format
        System.out.println(MessageCli.REVIEW_ENTRY_REVIEW_TEXT.getMessage(comment));

        // print follow up
        if (privateReview.getFollowUp().equals("y")) {
          // print follow up message
          System.out.println(MessageCli.REVIEW_ENTRY_FOLLOW_UP.getMessage(privateReview.getEmail()));
        } else {
          System.out.println(MessageCli.REVIEW_ENTRY_RESOLVED.getMessage(privateReview.getResponse()));
        }
      }

      /// --------------------
      /// print expert review
      /// --------------------
      else if (review instanceof ExpertReview) {
        expertReview = (ExpertReview) review; // cast review to type ExpertReview

        // print out entry header
        System.out.println(MessageCli.REVIEW_ENTRY_HEADER.getMessage(rating, "5", "Expert", ID, ReviewerName));
        // print comment with format
        System.out.println(MessageCli.REVIEW_ENTRY_REVIEW_TEXT.getMessage(comment));

        // if experts recommend
        if (expertReview.getRecommendation().equals("y")) {
          System.out.println(MessageCli.REVIEW_ENTRY_RECOMMENDED.getMessage());
        } // otherwise, print nothing else

        // if there are any images
        images = expertReview.getImages();
        if (!images.equals("")) {
          System.out.println(MessageCli.REVIEW_ENTRY_IMAGES.getMessage(images));
        }
      }

    }
  }

  public static Activity compareAvgRatings(Activity currentHighest, Activity currentActivity) {
    // if currentHighest is null, make currentActivity the highest by default
    if (currentHighest == null) {
      return currentActivity;
    }

    // averaged ratings
    int highestScore = currentHighest.averageRating();
    int activityScore = currentActivity.averageRating();

    if (activityScore > highestScore) { // what happens in a tie?
      return currentActivity;
    }

    // if currentActivity's score does not beat currentHighest
    return currentHighest;
  }

  public static int ratingLimits(int rating) {
    if (rating > 5) {
      return 5;
    } else if (rating < 1) {
      return 1;
    }

    return rating;
  }

}
