package nz.ac.auckland.se281;

public class Helper {
  
  public Helper(){}

  // get initials method
  public static String getInitials(String operatorName){
    // split operatorName by spaces
    String[] words = operatorName.split("\\s+");
    String initials = "";

    for(String element : words){
      // add the first character from each element and add it to initials string
      initials += element.charAt(0);
    }
    
    // capitalise string and return
    return initials.toUpperCase(); 
  }

  public static String ThreeDigitNumber(int num){
    
    
    // pad number zeroes until it is 3 digits long
    return String.format("%03d", num);
  }

}
