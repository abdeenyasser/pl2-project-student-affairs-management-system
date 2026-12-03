package model; import java.util.*; public class Instructor extends User {
 private List<String> assignedCourseCodes=new ArrayList<>(); public Instructor(){role=Role.INSTRUCTOR;} public Instructor(String id,String n,String e,String ph,String u,String p){super(id,n,e,ph,u,p,Role.INSTRUCTOR);}
 public List<String> getPermissions(){return Arrays.asList("RECORD_GRADES","RECORD_ATTENDANCE","VIEW_ASSIGNED_COURSES");}
 public boolean canTeachCourse(String code){return assignedCourseCodes.contains(code);} public List<String> getAssignedCourseCodes(){return new ArrayList<>(assignedCourseCodes);} public void setAssignedCourseCodes(List<String> v){assignedCourseCodes=new ArrayList<>(v);}
 public String toFileString(){return super.toFileString()+"|"+String.join(",",assignedCourseCodes);} public static Instructor fromFileString(String s){String[] a=s.split("\\|",-1);Instructor i=new Instructor(a[0],a[1],a[2],a[3],a[4],a[5]);if(a.length>7&&!a[7].isEmpty())i.setAssignedCourseCodes(Arrays.asList(a[7].split(",")));return i;}
}
