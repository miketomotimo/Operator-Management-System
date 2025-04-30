package nz.ac.auckland.se281;

abstract class Review {
  // protected fields, attributes of a reviewer

  protected String name;
  protected String rating; // 1-5 scale
  protected String comment;
  protected String id;
  protected Types.ReviewType type;

  public Review(String name, String rating, String comment, String activityId, int reviewId, Types.ReviewType type) {
    // reviews for activities
    this.name = name;
    this.rating = rating;
    this.comment = comment;
    this.id = activityId + "-R" + reviewId;
    this.type = type;
  }

  public String getName() {
    return name;
  }

  public String getRating() {
    return rating;
  }

  public String getComment() {
    return comment;
  }

  public String getID() {
    return id;
  }

  public Types.ReviewType getType() {
    return type;
  }

}
