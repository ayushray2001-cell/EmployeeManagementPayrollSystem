package com.corejava.employeepayroll.util;
import java.util.Scanner;
public final class InputValidator {
 private InputValidator(){}
 public static int readInt(Scanner s,String prompt){while(true){System.out.print(prompt);try{return Integer.parseInt(s.nextLine().trim());}catch(NumberFormatException e){System.out.println("Please enter a valid whole number.");}}}
 public static double readDouble(Scanner s,String prompt){while(true){System.out.print(prompt);try{double d=Double.parseDouble(s.nextLine().trim());if(d<0)throw new NumberFormatException();return d;}catch(NumberFormatException e){System.out.println("Please enter a valid non-negative number.");}}}
 public static String readText(Scanner s,String prompt){while(true){System.out.print(prompt);String v=s.nextLine().trim();if(!v.isEmpty())return v;System.out.println("Value cannot be empty.");}}
}
