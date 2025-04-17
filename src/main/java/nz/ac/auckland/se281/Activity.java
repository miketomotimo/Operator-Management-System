package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Activity {

  // private fields
  private String name;
  private Types.ActivityType type;
  private String id;
  private ArrayList<Review> ReviewList = new ArrayList<Review>();
  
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

  // add review to reviewlist
  public void addReview(Review review){
    
    ReviewList.add(review);
  }

  // return reviews
  public ArrayList<Review> getReviews(){
    return ReviewList;
  }

}
