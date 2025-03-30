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

  // get location data type from a string
  public static Types.Location setLocation(String location){
    // assign location enum from Types.java to location attribute
    if(location.equals("AKL") || location.equals("Auckland") || location.equals("Tāmaki Makaurau")){ 
      return Types.Location.AKL; 
    }
    else if(location.equals("HLZ") || location.equals("Hamilton") || location.equals("Kirikiriroa")){ 
      return Types.Location.HLZ; 
    }
    else if(location.equals("TRG") || location.equals("Tauranga") || location.equals("ranga")){
      return Types.Location.TRG; 
    }
    else if(location.equals("TUO") || location.equals("Taupo") || location.equals("Taupō-nui-a-Tia")){ 
      return Types.Location.TUO; 
    }
    else if(location.equals("WLG") || location.equals("Wellington") || location.equals("Te Whanganui-a-Tara")){ 
      return Types.Location.WLG; 
    }
    else if(location.equals("NSN") || location.equals("Nelson") || location.equals("Whakatu")){ 
      return Types.Location.NSN; 
    }
    else if(location.equals("CHC") || location.equals("Christchurch") || location.equals("Ōtautahi")){ 
      return Types.Location.CHC; 
    }
    else if(location.equals("DUD") || location.equals("Dunedin") || location.equals("Ōtepoti")){ 
      return Types.Location.DUD; 
    }
    return Types.Location.DUD; // fix later
  }

  public static String ThreeDigit(int num){
    // pad number zeroes until it is 3 digits long
    return String.format("%03d", num);
  }

  // loc format 
  public static String locFormat(String eng, String teReo){
    
    if(eng.equals(teReo)){
      return eng;
    }
    else{
      return eng + " | " + teReo;
    }
  }

}
