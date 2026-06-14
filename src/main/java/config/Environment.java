package config;

import static utils.Constants.ENV;
import static utils.Constants.UAT;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access =  AccessLevel.PRIVATE)
public class Environment {
  
  public static String getEnvironment(){
    String environment = System.getenv(ENV);
    if(environment != null){
      System.getProperty(ENV,environment);
    }
    return System.getProperty(ENV, UAT);
  }
}
