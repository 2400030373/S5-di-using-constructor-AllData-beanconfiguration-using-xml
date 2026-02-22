package com.klu;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student 
{
 //Non Primitive
 Course c1;
 //primitive Data
 int sid;
 String sname;
 String gender;
 double scgpa;
 //wrapper Classes 
 Integer sage;
 Float smarks;
 //Arrays Data
 String[] sisubjetcs;
 //Collection Frameworks
 List<String> cfriends;
 Set<String> fheroNames;
 Map<String, Integer> semMarks;
 public Student(Course c1, int sid, String sname, String gender, double scgpa, Integer sage, Float smarks,
   String[] sisubjetcs, List<String> cfriends, Set<String> fheroNames, Map<String, Integer> semMarks) 
 {
  
  this.c1 = c1;
  this.sid = sid;
  this.sname = sname;
  this.gender = gender;
  this.scgpa = scgpa;
  this.sage = sage;
  this.smarks = smarks;
  this.sisubjetcs = sisubjetcs;
  this.cfriends = cfriends;
  this.fheroNames = fheroNames;
  this.semMarks = semMarks;
 }
 public void display()
 {
  System.out.println("Student Details are");
  System.out.println("Id is:"+sid);
  System.out.println("Name is:"+sname);
  System.out.println("Gender is:"+gender);
  System.out.println("Cgpa is:"+scgpa);
  System.out.println("Age is:"+sage);
  System.out.println("Marks are:"+smarks);
  System.out.println("Student intrested subjects Are:");
  for(String s1:sisubjetcs)
  {
   System.out.println(s1);
  }
  System.out.println("Student close Friends are:"+cfriends);
  System.out.println("Student Favouurate HeroNames"+fheroNames);
  System.out.println("Student sem wise Marks"+semMarks);
  System.out.println("Course Name:"+c1.getCourseName()+"complete in"+c1.getDuration()+"months");
  
 }
 
 

}