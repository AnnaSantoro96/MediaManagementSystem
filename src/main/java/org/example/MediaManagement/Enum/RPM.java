package org.example.MediaManagement.Enum;

public enum RPM {
    RPM_33(33),
    RPM_45(45),
    RPM_78(78);

  private final int rpm;

  RPM(int rpm){
      this.rpm = rpm;
  }

  public int getRpm(){
      return rpm;
  }
}
