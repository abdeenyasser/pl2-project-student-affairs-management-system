package model; public class Program { private String programId,name; private Department department; public Program(){} public Program(String id,String n,Department d){programId=id;name=n;department=d;}
 public String getProgramId(){return programId;} public void setProgramId(String v){programId=v;} public String getName(){return name;} public void setName(String v){name=v;} public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
 public String toFileString(){return programId+"|"+name+"|"+(department==null?"":department.getDepartmentId());} public static Program fromFileString(String s){String[] a=s.split("\\|",-1);return new Program(a[0],a[1],null);}
}
