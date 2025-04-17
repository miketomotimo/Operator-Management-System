package nz.ac.auckland.se281;

abstract class Review {
  // protected fields, attributes of a reviewer
  
  protected String name;
  protected int rating; // 1-5 scale
  protected String comment; 
  protected String id;

  public Review(String name, int rating, String comment, String activityId, int reviewId){
    // reviews for activities
    this.name = name;
    this.rating = rating;
    this.comment = comment;
    this.id = activityId + "-R" + reviewId;
  }

  public String getName(){
    return name;
  }

  public int getRating(){
    return rating;
  }

  public String getComment(){
    return comment;
  }

  public String getID(){
    return id;
  }

}
