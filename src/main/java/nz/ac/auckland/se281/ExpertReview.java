package nz.ac.auckland.se281;

public class ExpertReview extends Review {
  // private fields
  private String recommend;
  private String images;

  public ExpertReview(String name, String rating, String comment, String activityId, int reviewId, String recommend) {
    super(name, rating, comment, activityId, reviewId, Types.ReviewType.EXPERT);
    this.recommend = recommend;
    images = "";
  }

  public String getRecommendation() {
    return recommend;
  }

  public void addImage(String image) {
    // if there are images already
    if (!images.equals("")) {
      images = images + "," + image;
    } else { // if there are no images yet
      images = image;
    }
  }

  public String getImages() {
    return images;
  }

}
