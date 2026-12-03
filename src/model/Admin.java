package model; import java.util.*; public class Admin extends User {
 public Admin(){role=Role.ADMIN;} public Admin(String id,String n,String e,String ph,String u,String p){super(id,n,e,ph,u,p,Role.ADMIN);}
 public List<String> getPermissions(){return Arrays.asList("STUDENT_MANAGEMENT","DEPARTMENT_MANAGEMENT","PROGRAM_MANAGEMENT","COURSE_MANAGEMENT","REPORTS","USER_MANAGEMENT");}
 public static Admin fromFileString(String s){String[] a=s.split("\\|",-1);return new Admin(a[0],a[1],a[2],a[3],a[4],a[5]);}
}
