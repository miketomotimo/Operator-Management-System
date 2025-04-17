package nz.ac.auckland.se281;

public class ExpertReview extends Review{
  // private fields
  private String recommend;

  public ExpertReview(String name, String rating, String comment, String activityId, int reviewId, String recommend){
    super(name, rating, comment, activityId, reviewId, Types.ReviewType.EXPERT);
    this.recommend = recommend;
  }

  public String getRecommendation(){
    return recommend;
  }
}
