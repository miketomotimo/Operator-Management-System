package nz.ac.auckland.se281;

public class PublicReview extends Review {
  // private fields
  private String anonimity;
  private Types.ReviewType type;

  public PublicReview(String name, int rating, String comment, String anonimity, String activityId, int reviewId){
    super(name, rating, comment, activityId, reviewId);
    this.anonimity = anonimity; // will always either be y or n
    this.type = Types.ReviewType.PUBLIC;
  }
  

}
