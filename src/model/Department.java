package model; import java.util.*; public class Department {
 private String departmentId,name; private List<Program> programs=new ArrayList<>(); public Department(){} public Department(String id,String n){departmentId=id;name=n;}
 public void addProgram(Program p){programs.add(p);} public boolean removeProgram(String id){return programs.removeIf(p->Objects.equals(p.getProgramId(),id));}
 public String getDepartmentId(){return departmentId;} public void setDepartmentId(String v){departmentId=v;} public String getName(){return name;} public void setName(String v){name=v;} public List<Program> getPrograms(){return new ArrayList<>(programs);} public void setPrograms(List<Program> v){programs=new ArrayList<>(v);}
 public String toFileString(){return departmentId+"|"+name;} public static Department fromFileString(String s){String[] a=s.split("\\|",-1);return new Department(a[0],a[1]);}
}
