package nz.ac.auckland.se281;


public class Operator {

  // instance attributes
  private String name;
  private Types.Location location;
  private String id;

  public Operator(String operatorName, Types.Location location, int idNum){
    this.name = operatorName;
    this.location = location;
    
    // assign operator ID
    this.id = Helper.getInitials(operatorName) + "-" +this.location.getLocationAbbreviation() + "-" + Helper.ThreeDigit(idNum);    


    // message when operator is created successfully
    String engName = this.location.getNameEnglish();
    String tereoName = this.location.getNameTeReo();
    System.out.println(MessageCli.OPERATOR_CREATED.getMessage(name, id, engName + " | " + tereoName));
  }

  public Types.Location getLocation(){
    return this.location;
  }

}
