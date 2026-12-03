package model; import java.util.*; public class Student extends User {
 private int level; private Department department; private Program program; public Student(){role=Role.STUDENT;} public Student(String id,String n,String e,String ph,String u,String p){super(id,n,e,ph,u,p,Role.STUDENT);}
 public Student(String id,String n,String e,String ph,String u,String p,int l,Department d,Program pr){this(id,n,e,ph,u,p);level=l;department=d;program=pr;}
 public List<String> getPermissions(){return Arrays.asList("REGISTER_COURSES","VIEW_OWN_ACADEMIC_HISTORY");} public int getLevel(){return level;} public void setLevel(int v){level=v;}
 public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;} public Program getProgram(){return program;} public void setProgram(Program v){program=v;}
 public String toFileString(){return super.toFileString()+"|"+level+"|"+(department==null?"":department.getDepartmentId())+"|"+(program==null?"":program.getProgramId());}
 public static Student fromFileString(String s){String[] a=s.split("\\|",-1);Student x=new Student(a[0],a[1],a[2],a[3],a[4],a[5]);if(a.length>7)x.level=Integer.parseInt(a[7]);return x;}
}
