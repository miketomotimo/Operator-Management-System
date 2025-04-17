package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Activity {

  // private fields
  private String name;
  private Types.ActivityType type;
  private String id;
  private ArrayList<Review> reviewList = new ArrayList<Review>();
  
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
    
    reviewList.add(review);
  }

  // return reviews
  public ArrayList<Review> getReviews(){
    return reviewList;
  }

  // return averaged rating of public and expert reviews 
  public int averageRating(){
    int avg = 0, reviewCount = 0;
    for(Review review : reviewList){
      
      if(!(review instanceof PrivateReview)){
        avg = avg + Integer.parseInt(review.getRating()); // get sum of ratings 
        reviewCount++;
      }
    }

    // divide by amount of reviews in reviewlist that isn't private
    if(reviewCount > 0){
      return (int) (avg / reviewCount);
    }
    else{
      return 0;
    }

  }

}
