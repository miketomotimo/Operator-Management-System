package nz.ac.auckland.se281;

public class PrivateReview extends Review{
  // private fields
  private String email;
  private String followUp;

  public PrivateReview(String name, String rating, String comment, String activityId, int reviewId, String email, String followUp){
    super(name, rating, comment, activityId, reviewId, Types.ReviewType.PRIVATE);
    this.email = email;
    this.followUp = followUp;
  }

  public String getEmail(){
    return email;
  }

  public String getFollowUp(){
    return followUp;
  }
  
}
