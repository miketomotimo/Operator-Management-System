package nz.ac.auckland.se281;

public class PublicReview extends Review {
  // private fields
  private String anonimity;

  public PublicReview(String name, String rating, String comment, String activityId, int reviewId, String anonimity){
    super(name, rating, comment, activityId, reviewId, Types.ReviewType.PUBLIC);
    this.anonimity = anonimity; // will always either be y or n
  }

  public String getAnonimity(){
    return anonimity;
  }
  

}
